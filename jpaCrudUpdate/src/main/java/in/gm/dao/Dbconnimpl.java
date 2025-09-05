package in.gm.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.hibernate.Transaction;

import in.gm.main.Entity.Student;

public class Dbconnimpl implements Dbconn {

	@Override
	public boolean update(int id1,Student std) {
		
		boolean status= false;
		
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		try {
			
			entityTransaction.begin();
			Student std1=entityManager.find(Student.class, id1);
			
			if (std1!=null) {
				
				std1.setRollno(std.getRollno());
				
				entityManager.merge(std1);
				entityTransaction.commit();
				status=true;
				
				
			} else {

				System.out.println("Student with ID " + std.getId() + " not found.");
	            status = false;
	            entityTransaction.rollback();
	            
	            
			}
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			status=false;
			entityTransaction.rollback();
			
		}
		 finally
	        {
				entityManager.close();
				entityManagerFactory.close();
			}
		return status;
	}

}
