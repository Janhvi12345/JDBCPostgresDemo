package jdbc_practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class loadEstablish {
public static void main(String[] args) {
	
	try {
		// Step 1- Load the Driver
	Class.forName("org.postgresql.Driver");
	System.out.println("Driver Loaded");
	
	// Step 2 - establish connection using 3 string arguments
	String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
	String user = "postgres";
	String password = "root";
	
	Connection con = DriverManager.getConnection(url, user, password);
	System.out.println("Connection done");
	
}
	catch(ClassNotFoundException e) {
		System.out.println("ClassNotFoundException occurred");
	}
	catch(SQLException e) {
		System.out.println("SQLException occured");
	}
}
}