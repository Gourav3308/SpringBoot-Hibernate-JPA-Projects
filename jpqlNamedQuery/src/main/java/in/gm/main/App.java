package in.gm.main;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import in.gm.main.beans.Student;



public class App 
{
    public static void main( String[] args )
    {
        EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("main-persistence-unit");
   
        EntityManager entityManager=entityManagerFactory.createEntityManager();
        
        try {
			TypedQuery<Student> s=entityManager.createNamedQuery("getdetails", Student.class);
		
            List<Student> std=s.getResultList();
            
            for (Student student : std) {
				System.out.println("-----------------------");
				System.out.println("ID "+ student.getId());
				System.out.println("ID "+ student.getName());
				System.out.println("ID "+ student.getRollno());
				System.out.println("ID "+ student.getMarks());
			}
        
        
        } catch (Exception e) {
			e.printStackTrace();
		}
        
        try {
			TypedQuery<Student> s=entityManager.createNamedQuery("getonedetails", Student.class);
			s.setParameter("newid",1);
		
            Student student=s.getSingleResult();
            
           
				System.out.println("-----------------------");
				System.out.println("ID "+ student.getId());
				System.out.println("ID "+ student.getName());
				System.out.println("ID "+ student.getRollno());
				System.out.println("ID "+ student.getMarks());
			
        
        
        } catch (Exception e) {
			e.printStackTrace();
		}
    
    }
}
