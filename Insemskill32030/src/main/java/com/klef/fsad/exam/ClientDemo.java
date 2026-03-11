package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Booking b1 = new Booking("Ramesh","2026-03-11","Confirmed");
        Booking b2 = new Booking("Suresh","2026-03-12","Pending");

        session.save(b1);
        session.save(b2);

        tx.commit();

        Query q = session.createQuery("from Booking");

        List<Booking> list = q.list();

        for(Booking b : list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus());
        }

        session.close();
        sf.close();
    }
}