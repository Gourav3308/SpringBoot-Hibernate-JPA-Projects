package in.gm.main.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.gm.main.beans.Items;
import in.gm.main.mapper.ItemsRowMapper;

@Repository
public class DbConnImp implements DbConn{

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	boolean status=false;
	@Override
	public boolean insertion(int id, String name, int price) {
		
//		try {
//		
//			String query="insert into items values(?,?,?)";
//			int count=jdbcTemplate.update(query, id,name,price);
//			
//			if(count>0) {
//				status=true;
//			}
//			else {
//				status=false;
//			}
//			
//			
//		} catch (Exception e) {
//			status=false;
//			e.printStackTrace();
//		}
//		
		return status;
	}
	
	
	
	@Override
	public boolean updation(int id, int price) {
		
//		try {
//			
//			String query="update items set price=? where id=?";
//			int count=jdbcTemplate.update(query, price, id);
//			
//			if(count>0) {
//				status=true;
//			}
//			else {
//				status=false;
//			}
//			
//			
//		} catch (Exception e) {
//			status=false;
//			e.printStackTrace();
//		}
		
		return status;
		
		
	}
	
	
	
	@Override
	public boolean deletion(int id) {
		
//		try {
//			
//			String query="delete from items where id=?";
//			int count=jdbcTemplate.update(query, id);
//			
//			if(count>0) {
//				status=true;
//			}
//			else {
//				status=false;
//			}
//			
//			
//		} catch (Exception e) {
//			status=false;
//			e.printStackTrace();
//		}
		return status;
	}
	
	
	
//	@Override
//	public List<Items> seletion() {
//				
//		String query= "select * from items";
//		List<Items> it=jdbcTemplate.query(query, new ItemsRowMapper());
//		return it;
//	}
	
	
	
	@Override
	public Items getOneItems(int id) {
		String query= "select * from items where id=?";
		Items items=jdbcTemplate.queryForObject(query, new ItemsRowMapper(),id);
		return items;
	}

}
