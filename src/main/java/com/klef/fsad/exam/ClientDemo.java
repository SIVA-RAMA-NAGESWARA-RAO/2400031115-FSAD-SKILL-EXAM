package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(CustomerAccount.class)
                .buildSessionFactory();

        // INSERT
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount acc = new CustomerAccount();
        acc.setName("Ravi Kumar");
        acc.setDescription("Premium savings account");
        acc.setDate(LocalDate.now());
        acc.setStatus("ACTIVE");
        acc.setEmail("ravi@klef.in");
        acc.setBalance(75000.00);

        session.save(acc);
        tx.commit();
        System.out.println("Record Inserted! ID = " + acc.getId());
        session.close();

        // UPDATE
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount existing = session2.get(CustomerAccount.class, acc.getId());
        existing.setName("Ravi Updated");
        existing.setStatus("INACTIVE");
        session2.update(existing);
        tx2.commit();
        System.out.println("Record Updated! Name = " + existing.getName() + " | Status = " + existing.getStatus());

        session2.close();
        factory.close();
    }
}