package in.gm.main.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ch.qos.logback.core.joran.action.ParamAction;

@Repository
public class InterfaceMap {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	
	public void mth() {
	
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("id", "63");
		param.addValue("name", "Skirt");
		param.addValue("price", "6300");
		
	   
	   String query="insert into items values(:id, :name, :price)";
	  int count= namedParameterJdbcTemplate.update(query, param);
	   
	   if(count>0) {
		   System.out.println("Successfully inserted");
	   }
	   else {
		   System.out.println("Insertion failed");
	   }
	}
}
