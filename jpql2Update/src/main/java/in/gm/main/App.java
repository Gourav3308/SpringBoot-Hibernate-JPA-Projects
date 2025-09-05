package in.gm.main;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.hibernate.Transaction;

import in.gm.main.beans.Student;

class App 
{
    public static void main( String[] args )
    {
        EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
        EntityManager entityManager=entityManagerFactory.createEntityManager();
        EntityTransaction et=entityManager.getTransaction();
        try {
        	et.begin();
        	String query="update Student s set s.marks=:newmarks where s.id=:newid ";
        	Query std = entityManager.createQuery(query);
			std.setParameter("newmarks",95.55f);
			std.setParameter("newid",2);
			int count=std.executeUpdate();
			if(count>0) {
				
	    		et.commit();
				System.out.println("updated successfully");
			}
			else {
				et.rollback();
				System.out.println("updated failed");
			}			
			
		} catch (Exception e) {
			et.rollback();
			e.printStackTrace();
		}
        finally {
			entityManager.close();
			entityManagerFactory.close();
		}
    }
}
