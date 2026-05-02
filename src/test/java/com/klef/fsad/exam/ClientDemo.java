package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.Query;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Service s1 = new Service("Maintenance", new Date(), "Pending");
        session.save(s1);

        System.out.println("Record Inserted Successfully!");

        tx.commit();
        session.close();

        session = sf.openSession();
        tx = session.beginTransaction();

        String hql = "update Service set name = :name, status = :status where id = :id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "Installation");
        query.setParameter("status", "Completed");
        query.setParameter("id", 1);   

        int rowsAffected = query.executeUpdate();

        System.out.println("Number of rows updated: " + rowsAffected);

        tx.commit();
        session.close();

      
        session = sf.openSession();

        String selectHQL = "from Service";
        Query selectQuery = session.createQuery(selectHQL);

        System.out.println("\n--- Service Table Data ---");

        for (Object obj : selectQuery.list()) {
            Service s = (Service) obj;
            System.out.println(
                    "ID: " + s.getId() +
                    ", Name: " + s.getName() +
                    ", Date: " + s.getDate() +
                    ", Status: " + s.getStatus()
            );
        }

        session.close();
        sf.close();
    }
}