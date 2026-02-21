package example.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class transaction {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/a5_jdbc";
		String user = "postgres";
		String password = "root";
		
		Connection con = DriverManager.getConnection(url, user, password);
		con.setAutoCommit(false);
		
		String withdrawl = "update bank set balance = balance - ? where accountno = ? ";
		String deposit = "update bank set balance = balance + ? where accountno = ?";
		
		PreparedStatement withdraw = con.prepareStatement(withdrawl);
		PreparedStatement deposited = con.prepareStatement(deposit);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount you have to transfer:");
		double bal = sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter your account number:");
		String acc = sc.nextLine();
		System.out.println("Enter the Reciever's account number");
		String racc = sc.nextLine();
		
		withdraw.setDouble(1, bal);
		withdraw.setString(2, acc);
		deposited.setDouble(1, bal);
		deposited.setString(2, racc);
		
		int ExecuteWithdraw = withdraw.executeUpdate();
		int ExecuteDeposit = deposited.executeUpdate();
		
		if(ExecuteWithdraw>0 && ExecuteDeposit>0) {
			con.commit();
			System.out.println("Transaction completed succesfully");
		}
		else {
			con.rollback();
			System.out.println("Transaction failed");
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
