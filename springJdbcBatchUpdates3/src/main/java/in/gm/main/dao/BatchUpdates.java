package in.gm.main.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSourceUtils;
import org.springframework.stereotype.Repository;

import in.gm.main.beans.Items;

@Repository
public class BatchUpdates {

	@Autowired
	private NamedParameterJdbcTemplate np;
	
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
		
		SqlParameterSource[] batch = SqlParameterSourceUtils.createBatch(items.toArray());

		
		String queryString="insert into items values(:id, :name, :price)";
		int[] count=np.batchUpdate(queryString,batch);
				
				
		for(int i : count)
		{
			System.out.println("success : "+i);
		}

	}
	
}
