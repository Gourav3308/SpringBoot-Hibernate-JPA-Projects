package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.Dbcon;

@SpringBootApplication
public class ConnectionPoolingApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(ConnectionPoolingApplication.class, args);
	
	   Dbcon d=context.getBean(Dbcon.class);
	   d.connecion32();
	}

}
