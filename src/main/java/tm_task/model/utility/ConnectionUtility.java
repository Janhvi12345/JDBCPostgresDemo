package tm_task.model.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUtility {

	static Connection con ;
	static {
	try {
		Class.forName("org.postgresql.Driver");
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		con = DriverManager.getConnection(url, user, password);
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
	public static Connection getConnection() {
		return con;
	}
}
