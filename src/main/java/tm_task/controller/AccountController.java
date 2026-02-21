package tm_task.controller;

import java.sql.Connection;
import java.sql.SQLException;

import tm_task.model.dao.AccountDao;
import tm_task.model.utility.ConnectionUtility;

public class AccountController {
AccountDao dao;
public AccountController() {
	dao = new AccountDao();
}

public boolean sendMoney(String sId, Double amount, String rId) {
	Connection con = ConnectionUtility.getConnection();
	try {
		con.setAutoCommit(false);
		//Debit from sender's side
		boolean r1 = dao.debitAmount(sId, amount);
		//Credit from reciever's side
		boolean r2 = dao.creditAmount(rId, amount);
		
		if(r1 && r2) {
			con.commit();
			return true;
		}
		else {
			con.rollback();
			return false;
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return false;
}
}
