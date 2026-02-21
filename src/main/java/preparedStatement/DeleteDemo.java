package preparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteDemo {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
		Connection con = DriverManager.getConnection(url);
		
		String query = "Delete FROM student where id =?";
		
		PreparedStatement ps = con.prepareStatement(query);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id you have to delete:");
		int id = sc.nextInt();
		sc.nextLine();
		ps.setInt(1, id);
		
		System.out.println(ps.execute());
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
