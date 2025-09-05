package in.gm.main.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.gm.main.beans.Items;
import in.gm.main.rowm.RowMapper2;

@Repository
public class Select {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void getValue() {
		
		String query = "select * from items";
		List<Items> items=jdbcTemplate.query(query, new RowMapper2());
		
		for (Items items2 : items) {
			System.out.println(items2.getId()+ " "+ items2.getName()+" "+items2.getPrice());
		}
	}

}
