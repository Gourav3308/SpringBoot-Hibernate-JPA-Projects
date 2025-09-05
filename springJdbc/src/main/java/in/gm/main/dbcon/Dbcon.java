package in.gm.main.dbcon;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dbcon {
	
	@Autowired
	private DataSource dataSource;
	
	public void getConnection()  {
		
		try (Connection con = dataSource.getConnection();
			)
		
		{			
			if(con!=null) {
				System.out.println("Connection successfully");
			}
			else {
				System.out.println("Connection failed");
			}
			
		} catch (Exception e) {
			System.out.println("Connection failed");
			e.printStackTrace();
		}
		
	}
	

}
