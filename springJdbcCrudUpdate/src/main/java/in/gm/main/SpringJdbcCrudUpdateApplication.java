package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.Update;

@SpringBootApplication
public class SpringJdbcCrudUpdateApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcCrudUpdateApplication.class, args);
	    
		Update up=context.getBean(Update.class);
		
		up.updatetmth();
	
	}

}
