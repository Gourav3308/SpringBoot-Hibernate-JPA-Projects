package in.gm.main.dao;

import java.util.List;
import java.util.Map;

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
		List<Map<String, Object>> items2=jdbcTemplate.queryForList(query);
		
		for (Map<String, Object> map : items2) {
			System.out.println(map.get("id")+" - "+map.get("item_name")+" - "+map.get("price"));
			System.out.println("--------------------------------");

		}
	}

}
