package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.BatchUpdates;

@SpringBootApplication
public class SpringJdbcBatchUpdatesApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcBatchUpdatesApplication.class, args);
	    
		 BatchUpdates bu=context.getBean(BatchUpdates.class);
		 bu.insertion();
	
	}

}
