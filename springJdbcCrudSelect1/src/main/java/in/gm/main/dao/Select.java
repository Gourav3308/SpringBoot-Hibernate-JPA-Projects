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
		int itemid=7;
		String query = "select * from items where id=?";
		Items items2=jdbcTemplate.queryForObject(query, new RowMapper2(), itemid);
		

		System.out.println(items2.getId()+ " "+ items2.getName()+" "+items2.getPrice());

	}

}
