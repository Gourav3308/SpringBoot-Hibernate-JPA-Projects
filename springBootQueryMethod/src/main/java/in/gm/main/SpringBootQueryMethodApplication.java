package in.gm.main;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.entity.Student;
import in.gm.main.service.StudentServ;
import in.gm.main.service.StudentServImpl;

@SpringBootApplication
public class SpringBootQueryMethodApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringBootQueryMethodApplication.class, args);
	
	   StudentServ serv= context.getBean(StudentServImpl.class);
	   
	   Student s=serv.getByRollnumber(65);
	   
	   if (s != null) {
		    System.out.println("ID :" + s.getId());
		    System.out.println("Name :" + s.getName());
		    System.out.println("Rollno :" + s.getRollno());
		    System.out.println("Marks :" + s.getMarks());
		} else {
		    System.out.println("Student not found with Roll Number 5");
		}
	   
	   
	   
//	   List<Student> s=serv.getByMGT(90);
//	   
//	   for (Student student : s) {
//		
//		   System.out.println("ID :" + student.getId());
//		   System.out.println("Name :" + student.getName());
//		   System.out.println("Rollno :" + student.getRollno());
//		   System.out.println("Marks :" + student.getMarks());
//	}
	   
	   
	   

	   
	}

}
