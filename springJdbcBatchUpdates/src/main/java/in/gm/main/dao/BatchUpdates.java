package in.gm.main.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.gm.main.beans.Items;

@Repository
public class BatchUpdates {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void insertion() {
		
		Items i1 = new Items();
		i1.setId(8);
		i1.setName("Pant");
		i1.setPrice(1000);
		
		Items i2 = new Items();
		i2.setId(9);
		i2.setName("Shirt");
		i2.setPrice(11000);
		
		Items i3 = new Items();
		i3.setId(10);
		i3.setName("Coat");
		i3.setPrice(6000);
		
		List<Items> items= new ArrayList<>();
		items.add(i1);
		items.add(i2);
		items.add(i3);
		
		
		String queryString="insert into items values(?,?,?)";
		int[] count=jdbcTemplate.batchUpdate(queryString, new BatchPreparedStatementSetter() {
			
			@Override
			public void setValues(PreparedStatement ps, int i) throws SQLException {
				
				Items it= items.get(i);
				ps.setInt(1, it.getId());
				ps.setString(2, it.getName());
				ps.setInt(3, it.getPrice());
			}
			
			@Override
			public int getBatchSize() {
				
				return items.size();
			}
		});
		for(int i : count)
		{
			System.out.println("success : "+i);
		}

	}
	
}
