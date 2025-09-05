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
    	
        Configuration cfg= new Configuration();
        cfg.configure("/in/gm/resources/hibernate.cfg.xml");
        
       
       SessionFactory sessionFactory= cfg.buildSessionFactory();
       Session session=sessionFactory.openSession();
       Transaction transaction=session.beginTransaction();
        
       try {
		  
   	    Employe employe=session.get(Employe.class, 2);
    	   
   	    if (employe!=null) {
   	    	
   	     employe.setName("Sonu");
   	     employe.setSalary(600000);
  	     session.saveOrUpdate(employe);

  	     transaction.commit();
  	     System.out.println("Success");
  	   
		} else {
			System.out.println("Record with id=1 not found.");
		}
   	      
    	   
	} catch (Exception e) {
		System.out.println("Fail");
		e.printStackTrace();
	}
    }
}
