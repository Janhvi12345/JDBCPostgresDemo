package load_register_driver;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class ConnectionUsing1StringArgument {
public static void main(String[] args) {
	// Step 1: Register the driver
	Driver d = new Driver();
	try {
	DriverManager.registerDriver(d);
	System.out.println("Driver registered Succesfully");
	
	//Step 2: Establishing the connection using 1 string argument- Query Parameter -> ?- tells end of the url and starting of the query parameter , &- separate multiple query parameters
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
		Connection con = DriverManager.getConnection(url);
		System.out.println("Established connection");
}
	catch(SQLException e) {
		System.out.println("Exception Occurred");
	}
	
	
}


}