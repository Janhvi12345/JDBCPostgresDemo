package close.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CloseConnDemo {
	public static void main(String[] args) {
		Connection con = null;
		try {
		// Step 1 :- Load the Driver
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded succesfully");
		

		//Step 2:- Establish the connection 1 way - using 3 string arguments
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres"; // Default user of postgresql
		String password = "root";
		
		
		 con = DriverManager.getConnection(url, user, password);// Abstraction- we do not know which is the implementation class of Connection Interface
				System.out.println("Connection succesfully established");
		
	}
		catch(SQLException e) {
			System.out.println("Exception occurred");
		}
		catch(ClassNotFoundException e) {
			System.out.println("Exception Occured");
		}
		finally {
			try {
				con.close();
				System.out.println("Connection closed");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
