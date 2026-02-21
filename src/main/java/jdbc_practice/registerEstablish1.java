package jdbc_practice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class registerEstablish1 {
public static void main(String[] args) {
	//Step 1 - Register the Driver
	Driver d = new Driver();
	try {
	DriverManager.registerDriver(d);
	System.out.println("Driver registered");
	
	// Step 2: establishing a connection using 1 string argument
	String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
	Connection con = DriverManager.getConnection(url);
	System.out.println("Connection Established");
	}
	catch(SQLException e) {
		e.getMessage();
	}
}
}
