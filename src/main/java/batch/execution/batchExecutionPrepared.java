package batch.execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class batchExecutionPrepared {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		String query1 = "Delete from student where id =?";
		
		PreparedStatement ps = con.prepareStatement(query1);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the 1st id:");
		int id1 = sc.nextInt();
		sc.nextLine();
		ps.setInt(1, id1);
		ps.addBatch();
		
		System.out.println("Enter the 2nd id:");
		int id2 = sc.nextInt();
		sc.nextLine();
		ps.setInt(1, id2);
		ps.addBatch();
		
		System.out.println("Enter the 3rd id:");
		int id3 = sc.nextInt();
		sc.nextLine();
		ps.setInt(1, id3);
		ps.addBatch();
		
		int[] result = ps.executeBatch();
		
		for(int i: result) {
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
