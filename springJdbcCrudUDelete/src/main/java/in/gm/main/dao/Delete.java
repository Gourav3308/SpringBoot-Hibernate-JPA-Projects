package in.gm.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Delete {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
public void deletetmth() {
		
		int id=6;
		
		try {
			String query="delete from items where id=?";
			int count=jdbcTemplate.update(query,id);
			
			if(count>0) {
				System.out.println("Deletion successfully");
			}
			else {
				System.out.println("Deletion failed");
			}
		} catch (Exception e) {
			System.out.println("Deletion failed");
			e.printStackTrace();
		}
	}


}
