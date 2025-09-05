package in.gm.main.dbcon;

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class Dbcon2 {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
public void getConnection()  {
		
		try	
		{	
			DataSource dataSource=jdbcTemplate.getDataSource();
			Connection con=dataSource.getConnection();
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
