package tm_task.view;

import java.util.Scanner;

import tm_task.controller.AccountController;

public class App {
AccountController controller;
Scanner sc;

public App() {
	controller = new AccountController();
	sc = new Scanner(System.in);
}

public boolean sendMoney() {
	System.out.println("Enter the sender account id:");
	String sId = sc.nextLine();
	System.out.println("Enter the amount to send:");
	Double amt = sc.nextDouble();
	sc.nextLine();
	System.out.println("Enter the reciever account id:");
	String rId = sc.nextLine();
	
	return controller.sendMoney(sId, amt, rId);
}

public static void main(String[] args) {
	App app = new App();
	if(app.sendMoney()) {
		System.out.println("Money send");
	}
	else {
		System.out.println("Transaction rolled back");
	}
}

}
