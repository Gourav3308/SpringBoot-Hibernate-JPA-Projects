package in.gm.main;

import in.gm.dao.Dbconn;
import in.gm.dao.Dbconnimpl;
import in.gm.main.Entity.Student;

public class App 
{
    public static void main( String[] args )
    {
        Student student= new Student();
       
      
       student.setRollno(61);
        
        
        Dbconn db= new Dbconnimpl();
        boolean b=db.update(2,student);
        
        if (b) {
			System.out.println("Success");
		} else {
			System.out.println("Fail");
		}
    }
}
