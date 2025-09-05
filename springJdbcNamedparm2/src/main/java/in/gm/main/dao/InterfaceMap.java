package in.gm.main.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InterfaceMap {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	public void mth() {
	
	   Map<String, Object> map=new HashMap<>();
	   map.put("id", "011");
	   map.put("name", "Kurtas");
	   map.put("price", "1100");
	   
	   String query="insert into items values(:id, :name, :price)";
	   int count= namedParameterJdbcTemplate.update(query, map);
	   
	   if(count>0) {
		   System.out.println("Successfully inserted");
	   }
	   else {
		   System.out.println("Insertion failed");
	   }
	}
}
