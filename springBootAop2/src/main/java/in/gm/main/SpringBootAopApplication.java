package in.gm.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.services.myServices;
import in.gm.main.services.myServices2;

@SpringBootApplication
public class SpringBootAopApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringBootAopApplication.class, args);
		
		myServices s=context.getBean(myServices.class);
		s.upiTransation();
		System.out.println();
		s.mobileTransation();
		System.out.println();
		s.BankTransation();
		
		System.out.println();
		
		myServices2 s2=context.getBean(myServices2.class);
		s2.setSecurity();
		
		
	}

}
