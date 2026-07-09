package com.sumit.hiber.hibernate_crash_course;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sumit.hiber.hibernate_crash_course.entities.Student;
import com.sumit.hiber.hibernate_crash_course.util.HibernateUtil;

public class StudentService {
	
	SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	 
	public void createStudent(Student student) {
		
		try(Session session =  sessionFactory.openSession()) {
			Transaction transaction = session.beginTransaction();
			session.persist(student);
			transaction.commit();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public Student getStudent(long studentId) {
		
		try(Session session =  sessionFactory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Student student = session.find(Student.class, studentId);
			transaction.commit();
			return student;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public Student updateStudent(long studentId, Student student) {
		
		try(Session session =  sessionFactory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Student oldStudent = session.find(Student.class, studentId);
			
			if(oldStudent != null) {
				oldStudent.setName(student.getName());
				oldStudent.setCollege(student.getCollege());
				
				oldStudent = session.merge(oldStudent);
			}
			transaction.commit();
			return oldStudent;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public void deleteStudent(long studentId) {
		
		try(Session session =  sessionFactory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Student oldStudent = session.find(Student.class, studentId);
			
			if(oldStudent != null) {
				session.remove(oldStudent);
			}
			transaction.commit();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
