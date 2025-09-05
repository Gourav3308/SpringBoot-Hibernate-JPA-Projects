package in.gm.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



import in.gm.beans.Employe;

public class App 
{
    public static void main( String[] args )
    {
    	Employe emp = new Employe();
    	emp.setId(2);
    	emp.setName("Rehan");
    	emp.setCity("Gaya");
    	emp.setSalary(6000000.69f);
    	
    	
        Configuration cfg= new Configuration();
        cfg.configure("/in/gm/resources/hibernate.cfg.xml");
        
       
       SessionFactory sessionFactory= cfg.buildSessionFactory();
       Session session=sessionFactory.openSession();
       Transaction transaction=session.beginTransaction();
        
       try {
		
//    	   session.save(emp);
    	   session.persist(emp);
    	   transaction.commit();
    	   System.out.println("Success");
    	   
	} catch (Exception e) {
		System.out.println("Fail");
		e.printStackTrace();
	}
    }
}
