package batch.execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class batchExecution {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		//Step-2 Connection
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password ="root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		//Step 3 creating statement
		Statement stm = con.createStatement();
		
		String query1 = "insert into student values(6,'Prachi',80.0, 9897954899, '2022-08-02')";
		String query2 = "insert into student values(7,'Vanshika',85.0, 9897954899, '2022-08-02')";
		String query3 = "insert into student values(8,'Aanya',95.0, 9897954899, '2022-08-22')";
		
		stm.addBatch(query1);
		stm.addBatch(query2);
		stm.addBatch(query3);
		
		int[] results = stm.executeBatch();
		for(int i:results) {
			System.out.println(i);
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
