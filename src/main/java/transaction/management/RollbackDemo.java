package transaction.management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class RollbackDemo {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		con.setAutoCommit(false);
		Statement stm = con.createStatement();
		String query1 = "delete from student where id = 9";
		String query2 = "delete from student where id=8";
		String query3 = "delete from student where id = 7";
		
		int rs1 = stm.executeUpdate(query1);
		int rs2 = stm.executeUpdate(query2);
		int rs3 = stm.executeUpdate(query3);
		
		System.out.println(rs1);
		System.out.println(rs2);
		System.out.println(rs3);
		
		if(rs1>0 && rs2>0 && rs3>0) {
			con.commit();
			System.out.println("Query Commited");
		}
		else {
			con.rollback();
			System.out.println("Query roll backed");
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
