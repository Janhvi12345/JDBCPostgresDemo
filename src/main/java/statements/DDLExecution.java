package statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DDLExecution {
public static void main(String[] args) {
	 try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
		Connection con = DriverManager.getConnection(url);
		
		
		// Create a statement
		Statement stm = con.createStatement();
		
//		String query = "create table teacher(id integer primary key, name character varying(30), subject character varying(50))";
//		boolean result = stm.execute(query);
//		System.out.println(result);
//		
		
		String query2 = "drop table teacher";
		System.out.println(stm.executeUpdate(query2));
		
		
	 } catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	 } catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	 
}
}
