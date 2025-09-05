package in.gm.main.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.gm.main.beans.Items;

public class ItemsRowMapper implements RowMapper<Items> {

	@Override
	public Items mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		int id3=rs.getInt("id");
		String name3=rs.getString("item_name");
		int price3=rs.getInt("price");
		
		Items i  = new Items();
		i.setId(id3);
		i.setName(name3);
		i.setPrice(price3);
		return i;
	}

}
