package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.beans.Student;

@SpringBootApplication
public class AnnotationApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(AnnotationApplication.class, args);
		
		Student s=(Student)context.getBean("student");
		s.display();
	}

}
