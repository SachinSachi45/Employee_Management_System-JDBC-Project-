package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static final String url = "jdbc:oracle:thin:@localhost:1523/mydb";
	private static final String user="sachin";
	private static final String password="rachha";
	
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection(url, user, password);
			System.out.println("connection succesfully");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return con;
	}
}
