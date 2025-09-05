package in.gm.main.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class myAspect {
	
	
	     
	    @Before("execution(* in.gm.main.services.myServices.*(..))")
	    public void notification() {
	        System.out.println("Notifications --------");
	    }

	    

}
