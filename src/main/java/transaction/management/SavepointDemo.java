package transaction.management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

public class SavepointDemo {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		con.setAutoCommit(false);
		Statement stm = con.createStatement();
		String query1 = "insert into student values(7,'Amrit', 85.0, 9846465484, '2007-06-14')";
		String query2 = "insert into student values(8,'Vanshika', 90.0, 874564578454, '2002-10-11')";
		String query3 = "insert into student values(9,'Rajni',83.0, 59645464845, '2014-07-17')";
		
		stm.executeUpdate(query1);
		Savepoint sp = con.setSavepoint();
		stm.executeUpdate(query2);
		stm.executeUpdate(query3);
		
		con.rollback(sp);
		con.commit();
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
