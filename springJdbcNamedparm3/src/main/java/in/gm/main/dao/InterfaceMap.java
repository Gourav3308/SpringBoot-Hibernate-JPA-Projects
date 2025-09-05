package in.gm.main.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import in.gm.main.beans.Beans1;

@Repository
public class InterfaceMap {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	public void mth() {
	
		Beans1 beans1= new Beans1();
		beans1.setId(89);
		beans1.setName("Frock");
		beans1.setPrice(2000);
		
	   BeanPropertySqlParameterSource bp= new BeanPropertySqlParameterSource(beans1);
	   
	   String query="insert into items values(:id, :name, :price)";
	   int count= namedParameterJdbcTemplate.update(query, bp);
	   
	   if(count>0) {
		   System.out.println("Successfully inserted");
	   }
	   else {
		   System.out.println("Insertion failed");
	   }
	}
}
