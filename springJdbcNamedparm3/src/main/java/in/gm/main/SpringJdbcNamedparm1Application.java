package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.dao.InterfaceMap;

@SpringBootApplication
public class SpringJdbcNamedparm1Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcNamedparm1Application.class, args);
	
	    InterfaceMap i=context.getBean(InterfaceMap.class);
	    i.mth();
	}

}
