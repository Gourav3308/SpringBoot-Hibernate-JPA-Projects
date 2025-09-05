package in.gm.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.hibernate.Transaction;

import in.gm.main.Entity.Student;

public class Dbconnimpl implements Dbconn {

	@Override
	public boolean insert(Student std) {
		
		boolean status= false;
		
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		try {
			
			entityTransaction.begin();
			entityManager.persist(std);
			entityTransaction.commit();
			status=true;
			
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
