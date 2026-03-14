package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        CustomerAccount c = new CustomerAccount();
        c.setName("Rahul");
        c.setDescription("Savings Account");
        c.setBalance(500000);
        c.setDate(new Date());
        c.setStatus("Active");

        session.persist(c);
        tx.commit();

        
        CustomerAccount ca = session.find(CustomerAccount.class, c.getId());

        if(ca != null)
        {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("Name: " + ca.getName());
            System.out.println(ca.getDescription() + ": " + ca.getBalance());
            System.out.println("Date: " + sdf.format(ca.getDate()));
            System.out.println("Status: " + ca.getStatus());
        }

        session.close();
        sf.close();
    }
}