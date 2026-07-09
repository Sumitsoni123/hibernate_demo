package com.sumit.hiber.hibernate_crash_course;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sumit.hiber.hibernate_crash_course.entities.Student;
import com.sumit.hiber.hibernate_crash_course.util.HibernateUtil;



public class App 
{
    public static void main( String[] args )
    {
    	
    	Student student = new Student();
    	student.setName("Sumit");
    	student.setActive(true);
    	student.setCollege("IIT");
    	student.setAbout("im a sde by nature");
    	student.setFatherName("DK Sinha");
    	student.setPhone("984698496");
    	
    	SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
    	
    	Session session = sessionFactory.openSession();
    	
    	Transaction transaction = null;
    	
    	try {
    		transaction = session.beginTransaction();
    		
//    		session.persist(student);
    		
    		transaction.commit();
    		
    		
    		System.out.println("Data saved successfully");
    	} catch(Exception e) {
    		
    		if(transaction !=null) {    			
    			transaction.rollback();
    		}
    		e.printStackTrace();
    	} finally {
    		session.close();
    	}
    }
}
