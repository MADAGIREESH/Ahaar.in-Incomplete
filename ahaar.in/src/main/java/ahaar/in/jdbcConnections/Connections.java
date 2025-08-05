package ahaar.in.jdbcConnections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connections {
	
	private static final String URL = "jdbc:mysql://localhost:3306/ahaar";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Gireesh@897838";
	private static Connection con;

	public static Connection getConnection() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return con;
		
	}

}
