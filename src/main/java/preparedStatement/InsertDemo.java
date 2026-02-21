package preparedStatement;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertDemo {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc?user=postgres&password=root";
		Connection con = DriverManager.getConnection(url);
		
//		PreparedStatement
//		a) for dynamic query
//        b) It is faster than Statement because the query is complied only once and execute multiple time with diff value but in the case of statement query compile everytime
		
		// DML => insert
		String query = "insert into student values(?,?,?,?,?)";
		
		PreparedStatement ps = con.prepareStatement(query);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id:");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the name:");
		String name = sc.nextLine();
		
		System.out.println("Enter the percentage:");
		Double perc = sc.nextDouble();
		sc.nextLine();
		
		System.out.println("Enter the phone:");
		long phone = sc.nextLong();
		sc.nextLine();
		
		System.out.println("Enter the date 'yyyy-mm-dd' :");
		String dob = sc.nextLine();
		
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setDouble(3, perc);
		ps.setLong(4, phone);
		ps.setDate(5, Date.valueOf(dob));
		
		// 2 ways 
		//1- execute()
		//2- executeUpdate()

		
//		System.out.println(ps.execute());
		
		System.out.println(ps.executeUpdate());
		 
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
