package in.gm.main;

import in.gm.dao.Dbconn;
import in.gm.dao.Dbconnimpl;
import in.gm.main.Entity.Student;

public class App 
{
    public static void main( String[] args )
    {
        Student student= new Student();
        
        
        Dbconn db= new Dbconnimpl();
        db.retrieve(2,student);
        
        
    }
}
