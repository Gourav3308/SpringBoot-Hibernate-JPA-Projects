package in.gm.main.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.gm.main.beans.Student;

@Configuration
public class config {
	
	@Bean("std")
	public Student createBean() {
		Student s=new Student();
		s.setName("Gourav");
		s.setRollno("061");
		return s;
	}

}
