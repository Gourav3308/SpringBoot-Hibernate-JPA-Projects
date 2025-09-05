package in.gm.main;

import in.gm.dao.Dbconn;
import in.gm.dao.Dbconnimpl;
import in.gm.main.Entity.Student;

public class App 
{
    public static void main( String[] args )
    {
        Student student= new Student();
        student.setId(2);
        student.setName("Krishna");
        student.setRollno(309);
        student.setMarks(98.9f);
        
        Dbconn db= new Dbconnimpl();
        boolean b=db.insert(student);
        
        if (b) {
			System.out.println("Success");
		} else {
			System.out.println("Fail");
		}
    }
}
