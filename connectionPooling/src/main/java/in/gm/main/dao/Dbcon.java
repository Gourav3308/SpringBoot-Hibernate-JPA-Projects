package in.gm.main.dao;

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Repository;

@Repository
public class Dbcon {

	@Autowired
	private DataSource dataSource;
	
	public void connecion32() {
		
		try (
				Connection n1=dataSource.getConnection();
				Connection n2=dataSource.getConnection();
				Connection n3=dataSource.getConnection();
				)
		{
		 
			System.out.println("success");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
