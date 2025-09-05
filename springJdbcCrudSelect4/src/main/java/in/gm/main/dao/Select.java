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
		int itemid=7;
		String query = "select * from items where id=?";
		
		Map<String, Object> map=jdbcTemplate.queryForMap(query, itemid);
		

		System.out.println(map.get("id")+" - "+map.get("item_name")+" - "+map.get("price"));

	}

}
