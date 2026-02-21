package statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class updateDemo {
public static void main(String[] args) {
	//Step 1: Load the Driver
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded");
		
		//Step 2: Establish the connection
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		System.out.println("Connection Done");
		
		
		// Step 3: Creating Statement
		Statement stm = con.createStatement();
		
		//Step 4: Executing the sql queries
		String updateQuery = "UPDATE student SET percentange = 95.0 where id = 4";
		int result = stm.executeUpdate(updateQuery);
		
		if(result>0) {
			System.out.println("Data updated succesfully");
		}
		else {
			System.out.println("failed to update data");
		}
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
