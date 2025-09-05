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
        	
        	String sql_query = "INSERT INTO student(id, name, rollno, marks) VALUES(:stdId, :stdName, :stdRollno, :stdMarks)";
        	
        	Query query = entityManager.createNativeQuery(sql_query, Student.class);
        	query.setParameter("stdId", 2);
        	query.setParameter("stdName", "Sonu");
        	query.setParameter("stdRollno", 306);
        	query.setParameter("stdMarks", 95.3f);
        	
        	int count = query.executeUpdate();
        	if(count > 0)
        	{
        		entityTransaction.commit();
        		System.out.println("insertion success");
        	}
        	else
        	{
        		entityTransaction.rollback();
        		System.out.println("insertion failed");
        	}
        }
        catch(Exception e)
        {
        	entityTransaction.rollback();
        	e.printStackTrace();
        }
        finally
        {
        	entityManager.close();
        	entityManagerFactory.close();
        }
    }
}
