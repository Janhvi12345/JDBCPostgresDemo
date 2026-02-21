package statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteDemo {
public static void main(String[] args) {
	//Step 1: load the driver
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded");
		
		//Step 2: establish connection 
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
		Connection con = DriverManager.getConnection(url);
		//Step 3: Creating statement
		Statement stm = con.createStatement();// non static method
		
		// Step 4: Executing the queries
		String deleteQuery = "DELETE FROM student WHERE id = 3";
		int result = stm.executeUpdate(deleteQuery);
		
		if(result>0) {
			System.out.println("Data deleted successfully");
		}
		else {
			System.out.println("failed to delete data");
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
