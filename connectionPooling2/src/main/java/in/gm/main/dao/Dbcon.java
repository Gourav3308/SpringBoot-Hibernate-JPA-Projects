package in.gm.main.dao;

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Repository;

import com.zaxxer.hikari.HikariDataSource;

@Repository
public class Dbcon {

	@Autowired
	private HikariDataSource dataSource;
	
	public void connecion32() {
		
		try (
				Connection n1=dataSource.getConnection();
				Connection n2=dataSource.getConnection();
				Connection n3=dataSource.getConnection();
				)
		{
		 
			int activeConnections = dataSource.getHikariPoolMXBean().getActiveConnections();
			int idleConnections = dataSource.getHikariPoolMXBean().getIdleConnections();
			int totleConnections = dataSource.getHikariPoolMXBean().getTotalConnections();
			
			System.out.println("Active Connections : "+activeConnections);
			System.out.println("Idle Connections : "+idleConnections);
			System.out.println("Totle Connections : "+totleConnections);

			
			System.out.println("success");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
