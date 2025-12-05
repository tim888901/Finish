package bankingSystem;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List;

public class MainSystem {
	public static void mainSystem(List<Registering>r, List<DepositorInfo>d, List<Record>rc) {
		RegisterLogic rl = new RegisterLogic();
		MenuMessage m1 = new MenuMessage ();
		LoginLogic l1 = new LoginLogic();
		QueryLogic q1 = new QueryLogic();
		Scanner input = new Scanner(System.in);
		int choose;
		boolean isRunning = true;
		while(isRunning) {
			m1.MainSystemMessage();
			try {
				choose = input.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Please enter number 1~4, not char");
				input.next();
				continue;
			}
		try {
		Case cs = Case.choose(choose);
		switch(cs) {
		case REGISTER -> rl.mainLogic(input, r, d);
		case LOGIN -> l1.mainLogic(input, r, d, rc);
		case QUERY -> q1.mainLogic(input, d);
		case EXIT ->{
			System.out.println("Thank you for using this system.");
			input.close();
			isRunning = false;
				}
			}
		}catch(IllegalArgumentException e) {
			System.out.println("Invalid choice. Please enter a number 1~4");
			}
		}
	}
}
