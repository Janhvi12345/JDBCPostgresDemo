package load_register_driver;
//import org.postgresql.Driver;

public class LoadDriverDemo {
	public static void main(String[] args) {
		try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver is loaded");
	}
		catch(ClassNotFoundException e) {
			System.out.println("Exception occurred");
		}

}
}