package in.gm.main;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import in.gm.main.beans.Student;

class App 
{
    public static void main( String[] args )
    {
        EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
        EntityManager entityManager=entityManagerFactory.createEntityManager();
        
        try {
        	String query="select en from Student en where en.id=:newid";
			TypedQuery<Student> std=entityManager.createQuery(query, Student.class);
			std.setParameter("newid",2);
			Student student=std.getSingleResult();
			
				System.out.println(student.getId());
				System.out.println(student.getName());
				System.out.println(student.getRollno());
				System.out.println(student.getMarks());
				System.out.println("--------------------------------");
			
		} catch (Exception e) {
			
		}
        finally {
			entityManager.close();
			entityManagerFactory.close();
		}
    }
}
