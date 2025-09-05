package in.gm.main.rowm;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.gm.main.beans.Items;

public class RowMapper2  implements RowMapper<Items>{

	@Override
	public Items mapRow(ResultSet rs, int rowNum) throws SQLException {
		
	   int id=rs.getInt("id");
	   String name=rs.getString("item_name");
	   int price=rs.getInt("price");
	   
	   Items items=new Items();
	   
	   items.setId(id);
	   items.setName(name);
	   items.setPrice(price);
		
	   
	    
		return items;
	}

}
