package load_register_driver;
import org.postgresql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class RegisterDriverDemo {

	public static void main(String[]args) {
		Driver d = new Driver();
		try {
		DriverManager.registerDriver(d); // Creating the object of Driver class(Implementation Class) registerDriver internally do the upcasting making the link between jdbc and driver software.
		System.out.println("Driver registered successfully");
		
	}
		catch(SQLException e) {
			System.out.println("SQLException occurs");
		}
}
}