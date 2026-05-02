package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Course.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try 
        
       
        {
            
            // I. Insert Record
          
            Transaction tx = session.beginTransaction();

            Course course = new Course(
                    "Hibernate",
                    "ORM Framework",
                    new Date(),
                    "Active"
            );

            session.save(course);
            tx.commit();

            int generatedId = course.getId();
            System.out.println("Inserted Course ID: " + generatedId);

            
            // II. View Record by ID
           
            Session session2 = factory.openSession();

            Course c = session2.get(Course.class, generatedId);

            if (c != null) 
            {
                System.out.println("\nCourse Details:");
                System.out.println("ID: " + c.getId());
                System.out.println("Name: " + c.getName());
                System.out.println("Description: " + c.getDescription());
                System.out.println("Date: " + c.getDate());
                System.out.println("Status: " + c.getStatus());
            } 
            else 
            {
                System.out.println("Course not found!");
            }

            session2.close();
        } 
        finally 
        {
            session.close();
            factory.close();
        }
    }
}
