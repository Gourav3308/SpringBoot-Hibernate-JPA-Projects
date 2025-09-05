package in.gm.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Update {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void updatetmth() {
		
		int id=7;
		int price=1500;
		try {
			String query="update items set price=? where id=?";
			int count=jdbcTemplate.update(query, price,id);
			
			if(count>0) {
				System.out.println("Updation successfully");
			}
			else {
				System.out.println("Inserton failed");
			}
		} catch (Exception e) {
			System.out.println("Updation failed");
			e.printStackTrace();
		}
	}

}
