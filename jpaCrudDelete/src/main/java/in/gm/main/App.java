package in.gm.main;

import in.gm.dao.Dbconn;
import in.gm.dao.Dbconnimpl;
import in.gm.main.Entity.Student;

public class App 
{
    public static void main( String[] args )
    {
       
        Dbconn db= new Dbconnimpl();
        boolean b=db.delete(1);
        
        if (b) {
			
        	System.out.println("Deleted successfully");
		} else {
			System.out.println("not deleted");
		}
        
        
    }
}
