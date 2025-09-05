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
    	
    	
    	
        Configuration cfg= new Configuration();
        cfg.configure("/in/gm/resources/hibernate.cfg.xml");
        
       
       SessionFactory sessionFactory= cfg.buildSessionFactory();
       Session session=sessionFactory.openSession();
       Transaction transaction=session.beginTransaction();
        
       try {
		

    	   Employe employe=session.get(Employe.class, 1);
    	   transaction.commit();
    	   System.out.println(employe.getId());
    	   System.out.println(employe.getName());
    	   System.out.println(employe.getSalary());
    	   System.out.println(employe.getCity());
    	   
	} catch (Exception e) {
		System.out.println("Fail");
		e.printStackTrace();
	}
    }
}
