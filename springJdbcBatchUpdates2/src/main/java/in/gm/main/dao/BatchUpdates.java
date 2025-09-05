package in.gm.main.dao;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;



@Repository
public class BatchUpdates {

	@Autowired
	private NamedParameterJdbcTemplate nm;
	
	public void insertion() {
		
		Map<String, Object>map1=new HashMap<>();
		map1.put("1", "01");
		map1.put("2", "aaa");
		map1.put("3", "5000");
		
		Map<String, Object>map2=new HashMap<>();
		map2.put("1", "02");
		map2.put("2", "bbb");
		map2.put("3", "6000");
		
		Map<String, Object>map3=new HashMap<>();
		map3.put("1", "03");
		map3.put("2", "ccc");
		map3.put("3", "7000");
		
		Map[] map= {map1,map2,map3};
		
		String queryString="insert into items values(:1,:2,:3)";
		 int count[]=nm.batchUpdate(queryString, map);
			
		for(int i : count)
		{
			System.out.println("success : "+i);
		}

	}
	
}
