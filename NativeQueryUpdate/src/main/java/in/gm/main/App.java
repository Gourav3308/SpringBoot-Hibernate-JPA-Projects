package in.gm.main;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.hibernate.Transaction;

import in.gm.main.entity.Student;

public class App {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("main-persistence-unit");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction=entityManager.getTransaction();
        
        try {
        	entityTransaction.begin();
            String query2 = "update student set marks=:newmarks where id=:newid";
            Query query = entityManager.createNativeQuery(query2, Student.class);

           query.setParameter("newmarks", 99.3f);
           query.setParameter("newid", 1);
           int count=query.executeUpdate();
           if(count>0) {
        	   
        	   entityTransaction.commit();
        	   System.out.println("Updated successfully");
           }
           else {
			entityTransaction.rollback();
			System.out.println("Updatation failed");
		}

        } catch (Exception e) {
        	entityTransaction.rollback();
            e.printStackTrace();
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
