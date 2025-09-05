package in.gm.main;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.entity.Student;
import in.gm.main.service.StdService;
import in.gm.main.service.StdServiceimpl;

@SpringBootApplication
public class SpringJpaCrudApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJpaCrudApplication.class, args);
	
	   StdService service= context.getBean(StdServiceimpl.class);
	   
	   
	   // insertion part
	   
//	   Student student= new Student();
//	   student.setId(3);
//	   student.setName("Rehan");
//	   student.setRollno(65);
//	   student.setMarks(94.5f);
//	
//	   boolean b=service.insert(student);
//	   if (b) {
//		System.out.println("Successfully inserted");
//	}
//	   else {
//		   System.out.println("insertion failed");
//	}
	   
	   
	   // selectall details
//	   List<Student> st=service.selectAll();
//	   
//	   for (Student student : st) {
//		System.out.println("Id :"+ student.getId());
//		System.out.println("Name :"+ student.getName());
//		System.out.println("Rollno :"+ student.getRollno());
//		System.out.println("Marks :"+ student.getMarks());
//		System.out.println("-------------------------------------------");
//	}
//	   
	   
	   
	   
	   // select one details
//	   Optional<Student> s = service.selectOne(2);
//
//	   if (s.isPresent()) {
//	       Student std = s.get();
//	       System.out.println("ID : " + std.getId());
//	       System.out.println("Name : " + std.getName());
//	       System.out.println("Rollno : " + std.getRollno());
//	       System.out.println("Marks : " + std.getMarks());
//	   } else {
//	       System.out.println("Student not found");
//	   }
	   
	   
	   
	   // updation
	   
//	   boolean b=service.updation(1, 98.6f);
//	   if (b) {
//		System.out.println("Successfully updated");
//	}
//	   else {
//		   System.out.println("updation failed");
//	}
	   
	   
	   
	   
	   // delete by id
	   
//	   boolean b=service.deletionbyid(3);
//	   if (b) {
//		System.out.println("Deleted successfully");
//	}
//	   else {
//		   System.out.println("Deletion failed");
//	}
	   
	   
	   // delete all
	   boolean b=service.deletionAll();
	   if (b) {
		System.out.println("Deleted successfully");
	}
	   else {
		   System.out.println("Deletion failed");
	}
	   

	}

}
