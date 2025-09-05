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
public class myAspect {
	
	
	//@Before("execution (* in.gm.main.services.myServices.*())")
	//@After("execution (* in.gm.main.services.myServices.*())")
	
	@Order(2)
	@Around("execution (* in.gm.main.services.myServices.*(..))")
	public void logging(ProceedingJoinPoint pjp) throws Throwable {
		System.out.println("Logging codes");
		
		pjp.proceed();
		System.out.println("Logging codes");
		
	}
	
	@Order(1)
	@Before("execution (* in.gm.main.services.myServices.mobileTransation(..)) || "
			+ "execution (* in.gm.main.services.myServices.BankTransation(..))")
	public void notification() {
		System.out.println("Notifications --------");
	}

}
