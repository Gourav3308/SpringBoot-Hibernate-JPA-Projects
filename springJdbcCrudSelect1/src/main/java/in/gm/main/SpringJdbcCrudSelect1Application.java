package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.Select;

@SpringBootApplication
public class SpringJdbcCrudSelect1Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcCrudSelect1Application.class, args);
	
	    Select s=context.getBean(Select.class);
	    s.getValue();
	}

}
