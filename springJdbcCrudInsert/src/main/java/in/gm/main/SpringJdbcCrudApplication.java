package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.Insert;

@SpringBootApplication
public class SpringJdbcCrudApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcCrudApplication.class, args);
	
	 Insert in=context.getBean(Insert.class);
	 in.insertmth();
	
	}

}
