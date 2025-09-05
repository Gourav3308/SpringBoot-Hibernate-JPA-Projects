package in.gm.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.gm.main.beans.Student;

public class App 
{
    public static void main( String[] args )
    {
    	 Student st= new Student();
         
         st.setName("Gourav");
         st.setRollno(61);
         st.setMarks(95.6f);
         
         
         Configuration cfg= new Configuration();
         cfg.configure("/in/gm/main/resources/hibernate.cfg.xml");
         
         SessionFactory sessionFactory = cfg.buildSessionFactory();
         Session session = sessionFactory.openSession();
         Transaction transaction = session.beginTransaction();
         
         try
         {
         	session.save(st);
             transaction.commit();
             System.out.println("success");
         }
         catch(Exception e)
         {
         	transaction.rollback();
         	System.out.println("fail");
         	e.printStackTrace();
         }
         finally
         {
         	session.close();
         	sessionFactory.close();
         }

    }
}
