package in.gm.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.hibernate.Transaction;

import in.gm.main.Entity.Student;

public class Dbconnimpl implements Dbconn {


	@Override
	public boolean delete(int id1) {
		boolean status= false;
		
		
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		
		
		try {
			 EntityTransaction tx = entityManager.getTransaction();
		        tx.begin();

		        Student std1 = entityManager.find(Student.class, id1);

		        if (std1 != null) {
		            entityManager.remove(std1);
		            status = true;
		        } else {
		            System.out.println("Student with ID " + id1 + " not found.");
		        }

		        tx.commit();
		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        entityManager.close();
		        entityManagerFactory.close();
		    }

		    return status;
		}}