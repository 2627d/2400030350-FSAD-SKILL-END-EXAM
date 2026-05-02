package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        insertSupplier();
        updateSupplier(1);
    }

    // INSERT
    public static void insertSupplier() 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier(
                "ABC Traders",
                "Electronics Supplier",
                new Date(),
                "Active"
        );

        session.save(s);

        tx.commit();
        session.close();

        System.out.println("Inserted Successfully");
    }

    // UPDATE
    public static void updateSupplier(int id) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Supplier s = session.get(Supplier.class, id);

        if (s != null) 
        {
            s.setName("Updated Supplier");
            s.setStatus("Inactive");

            session.update(s);
            System.out.println("Updated Successfully");
        } 
        else 
        {
            System.out.println("Supplier Not Found");
        }

        tx.commit();
        session.close();
    }
}