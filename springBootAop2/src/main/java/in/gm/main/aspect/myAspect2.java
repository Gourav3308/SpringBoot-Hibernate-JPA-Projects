package in.gm.main.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1) 
public class myAspect2 {
	
	 
    @Before("execution(* in.gm.main.services.*.*(..))")
    public void logging() {
        System.out.println("Logging codes");
    }

}
