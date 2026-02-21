package preparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class updateDemo {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
		Connection con = DriverManager.getConnection(url);
		
		String query = "UPDATE student SET percentange =? where id = ? ";
		PreparedStatement ps = con.prepareStatement(query);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id who have to update:");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the percentage:");
		double perc = sc.nextDouble();
		sc.nextLine();
		
		ps.setInt(2, id);
		ps.setDouble(1, perc);
		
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
