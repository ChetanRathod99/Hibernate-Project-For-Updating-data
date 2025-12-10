package com.main.exmaple.HibernateProjectFour;

import java.util.Scanner;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc  = new Scanner(System.in);
    	
    	// Loding the Congiguration and and creating the configurationes 
    	SessionFactory factory =  new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        
        // opening session
        Session session = factory.openSession();
        
        // begin the transctions 
        Transaction tx = session.beginTransaction();
        
        System.out.println("Enter the id for update");
        
        int id = sc.nextInt();
        
        Student student = session.get(Student.class, id);
        
        if(student != null) {
        	System.out.println("Enter the name and email");
        	String name = sc.next();
        	String  email = sc.next();
        	
        	student.setName(name);
        	student.setEmail(email);
        	
        	// performing the operationes 
        	session.persist(student);
        	System.out.println("Updated  successfully");
        }
        else {
        	System.out.println("Studnetwith id "+id+" not found update");
        }
        
        // commit the transctiones 
        tx.commit();
        
        
        // close the session  and session  factory
        session.close();
        factory.close();
        sc.close();
    }
}
