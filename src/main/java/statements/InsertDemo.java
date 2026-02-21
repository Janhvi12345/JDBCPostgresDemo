package statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDemo {
public static void main(String[] args) {
	
	//Step 1: Load the driver
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded");
		
		//Step 2: Establish the connection
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		System.out.println("Connection done");
		
		// Step 3: Creating Statement Object
		Statement stm = con.createStatement(); // this is basically hiding the implementation class of Statement and creating it's object internally
		
		//Step 4: Executing the sql query(insert)
//		DML => Data Manipulation Language- insert, delete, update
//				there are 2 ways to insert the data
//				1)- execute()-
//                  It is the non static method in statement
//                  It takes all sql query as an input parameter
//                  return boolean value
//                		  true- dql(select)
//                		  false- for DML
//               2) executeUpdate()-
//                   It is the non static method in statement
//                   It takes dml and ddl sql query as an input parameter
//                   If we give dql query as an input parameter it gives SQLException
//                   it return type is 'int'
		
		
		
		// using execute() method
//		String insertQuery = "insert into student values(4,'Naman' , 90.0, 88754646484, '2005-01-08')";
//		boolean result = stm.execute(insertQuery);
//		System.out.println(result);
		
		// Using executeUpdate method
		String insertQuery = "insert into student values(5,'Amrit' , 80.0, 887545465484, '2007-07-14')";
		int result = stm.executeUpdate(insertQuery);
		
		if(result>0) {
			System.out.println("Data inserted succesfully");
		}
		else {
			System.out.println("Failed to insert data");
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
