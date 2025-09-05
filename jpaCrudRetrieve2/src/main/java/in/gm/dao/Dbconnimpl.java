package in.gm.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.hibernate.Transaction;

import in.gm.main.Entity.Student;

public class Dbconnimpl implements Dbconn {

	@Override
	public void retrieve(int id1,Student std) {
		
		boolean status= false;
		
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		
		
		try {
				
				Student std1=entityManager.find(Student.class, id1);
				
				System.out.println(std1.getId());
				System.out.println(std1.getName());
				System.out.println(std1.getRollno());
				System.out.println(std1.getMarks());
				
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		
			
		}
		 finally
	        {
				entityManager.close();
				entityManagerFactory.close();
			}
			}

}
