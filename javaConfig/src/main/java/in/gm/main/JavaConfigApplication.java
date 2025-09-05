package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.beans.Student;

@SpringBootApplication
public class JavaConfigApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(JavaConfigApplication.class, args);
		
		Student st=(Student)context.getBean("std");
		st.display();
	}

}
