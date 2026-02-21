package statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class fetchDemo {
public static void main(String[] args) {
	//Load the Driver
	try {
		Class.forName("org.postgresql.Driver");
		
    //Step2- Establish the connection
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		
		//Step 3:- Creating a statement 
		Statement stm = con.createStatement();
		// step 4- fetch the data(DQL)
		String query = "select * from student";
		// execute and getResultSet() -> true
		// executeQuery
		
//		boolean res = stm.execute(query);
//		ResultSet rs = stm.getResultSet();
//		
//		while(rs.next()) {
//			System.out.println(rs.getInt(1) + ","+ rs.getString("name")+ ","+ rs.getDouble(3) + "," + rs.getLong("phone")+ "," + rs.getDate(5));
//		}
		
		
		ResultSet rs2 = stm.executeQuery(query);
		while(rs2.next()) {
			System.out.println(rs2.getInt(1) + ","+ rs2.getString("name")+ ","+ rs2.getDouble(3) + "," + rs2.getLong("phone")+ "," + rs2.getDate(5));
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
