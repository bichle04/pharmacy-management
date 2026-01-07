package qliHieuThuoc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataHT {
	static Connection getConnection() throws ClassNotFoundException, SQLException {	
		try {
			Connection connection = null;
			String userName = "sa";
			String password = "1234567";
			String url = "jdbc:sqlserver://LAPTOP-74BED66L\\SQLEXPRESS:1433;databaseName=QLHT";
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
				connection = DriverManager.getConnection(url, userName, password );	
				return connection;		
		} catch(Exception e) {
			System.out.println("Connect error");
		}
		return null;
		
	}
}