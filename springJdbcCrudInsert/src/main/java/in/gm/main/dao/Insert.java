package in.gm.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Insert {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void insertmth() {
		
		int id=100;
		String name="Pant";
		int price=1100;
		try {
			String query="insert into items values(?,?,?)";
			int count=jdbcTemplate.update(query, id,name,price);
			
			if(count>0) {
				System.out.println("Inserton successfully");
			}
			else {
				System.out.println("Inserton failed");
			}
		} catch (Exception e) {
			System.out.println("Inserton failed");
			e.printStackTrace();
		}
	}
	

}
