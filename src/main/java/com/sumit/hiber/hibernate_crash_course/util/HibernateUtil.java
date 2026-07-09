package com.sumit.hiber.hibernate_crash_course.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	
	private static SessionFactory sessionFactory;
	
	static {
		try {
			if(sessionFactory == null) {
				
				sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
				
				
			}
		} catch(Exception e) {
			
			throw new RuntimeException("failed to create sessionFactory "+e.getMessage());
		}
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
