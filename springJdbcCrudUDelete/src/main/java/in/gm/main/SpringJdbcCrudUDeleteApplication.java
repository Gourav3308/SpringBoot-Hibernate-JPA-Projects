package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.Delete;

@SpringBootApplication
public class SpringJdbcCrudUDeleteApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcCrudUDeleteApplication.class, args);
	
	   Delete dl=context.getBean(Delete.class);
	   dl.deletetmth();
	
	
	}

}
