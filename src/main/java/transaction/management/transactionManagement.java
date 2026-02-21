package transaction.management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class transactionManagement {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		con.setAutoCommit(false);
		Statement stm = con.createStatement();
		String query = "insert into student values(9,'Amrit',85.0, 89885646578, '2007-06-14') ";
		
		System.out.println(stm.executeUpdate(query));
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
