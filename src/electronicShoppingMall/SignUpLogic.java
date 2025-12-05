package electronicShoppingMall;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;

public class SignUpLogic {
	public static void signUp(Scanner i, List<Members>m) {
		String gender = "male";
		int select;
		boolean isRunning = true;
		while(isRunning) {
		System.out.println("Please tell me your name:");
		String name = i.next();
		System.out.println("Please tell me your gender:"
				+ "\n (1.male, 2.female, 3.exit)");
		try {
			select = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please select number 1~3, not char if input over range,"
					+ "\n Treat as invalid input");
			i.next();
			continue;
		}
		switch(select) {
		case 1 -> System.out.println("Hello, Mr. "+name);
		case 2 -> {
			gender = "female";
			System.out.println("Hello, Miss "+name);
		}
		case 3 -> {
			System.out.println("cancel sign up.");
			return;
		}
		default -> {
			System.out.println("Invalid input");
			continue;
			}
		}
		System.out.println("Please create an account that will be used for future logins:");
		String account = i.next();
		System.out.println("Please create an password that will be used for future logins");
		String password = i.next();
		m.add(new Members(name, gender, account, password));
		isRunning = false;
		}
	}
}
