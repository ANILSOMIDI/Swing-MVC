package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static Connection getConnection() {
		Connection conn = null;
		
		try {
			System.out.println(" Loading MySQL JDBC driver...");
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println(" Driver loaded successfully..");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/marketing","root","Anil@123");
			System.out.println(" Connection established to 'marketing' database.");
		} catch (ClassNotFoundException e) {
			System.out.println(" JDBC Driver class not found. check classpath and JAR setup.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println(" Failed to connect to database. check URL, username, or password.");
			e.printStackTrace();
		}
		
		return conn;
	}
}