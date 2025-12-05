package movieBooking;
import java.util.List;
import java.util.Scanner;

public class AdministratorLogic {
	public void mainLogic(Scanner i, List<Customer>c) {
		String password;
		int count = 0;
		boolean run = true;
		while(run) {
		System.out.println("Enter administrator password:(or input b to back menu)");
		password = i.next();
		if(password.equalsIgnoreCase("b")) {
			run = false;
		}
		if(!password.equalsIgnoreCase("b")) {
		if(password.equalsIgnoreCase("AA8809")) {
			System.out.println("Login successful");
			if(c.isEmpty()) {
				System.out.println("No customers yet");
			}else if(!c.isEmpty()) {
				System.out.println("====All customer consumption records====");
				c.forEach(n->{
					System.out.println(n);
				});
				run = false;
			}
		}if(!password.equalsIgnoreCase("AA8809")) {
			System.out.println("Input error");
			count++;
		}if(count >= 3) {
			System.out.println("Please log in again later.");
			run = false;
				}
			}
		}
	}
}
