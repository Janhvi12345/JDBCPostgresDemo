package tm_task.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import tm_task.model.utility.ConnectionUtility;

public class AccountDao {
Connection con;
PreparedStatement ps;
public AccountDao(){
	con = ConnectionUtility.getConnection();
}

public boolean debitAmount(String sId , Double amount) {
	String query = "update account set balance = balance -? where acc_id = ? and balance > ?";
	try {
		ps = con.prepareStatement(query);
		ps.setDouble(1, amount);
		ps.setString(2, sId);
		ps.setDouble(3, amount);
		if(ps.executeUpdate()>0) {
			return true;
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}

public boolean creditAmount(String rId, Double amount) {
	String query = "update account set balance = balance +? where acc_id = ?";
	try {
		ps = con.prepareStatement(query);
		ps.setDouble(1, amount);
		ps.setString(2, rId);
		
		if(ps.executeUpdate()>0) {
			return true;
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}

//public static void main(String[] args) {
//	AccountDao dao = new AccountDao();
//	System.out.println(dao.con);
//}
}
