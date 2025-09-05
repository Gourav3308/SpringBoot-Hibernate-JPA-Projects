package in.gm.main;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.gm.main.beans.Items;
import in.gm.main.service.DbService;
import in.gm.main.service.DbServiceImp;

@SpringBootApplication
public class SpringbootDaoApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringbootDaoApplication.class, args);
	
		DbService d=context.getBean(DbServiceImp.class);
//		boolean b=d.insert(102, "Belt", 700);
//		
//		if(b) {
//			System.out.println("Successfully inserted");
//		}
//		else {
//			System.out.println("insertion failed");
//		}
//	
		
		
		
//		
//		boolean b=d.update(96, 1000);
//		
//		if(b) {
//			System.out.println("Successfully updated");
//		}
//		else {
//			System.out.println("Updation failed");
//		}
		
		
		
		
		
//		
//		boolean b=d.delete(96);
//		
//		if(b) {
//			System.out.println("Delete Successfully");
//		}
//		else {
//			System.out.println("Deletion failed");
//		}

//		List<Items> it=d.select();
//		for (Items items : it) {
//			System.out.println(items.getId()+ "-"+ items.getName()+"-"+ items.getPrice());
//		}
		
		Items items=d.get1iteItems(100);
		System.out.println(items.getId()+ "  "+ items.getName()+ "  "+ items.getPrice());
	}

}
