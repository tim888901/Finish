package breedingDogs;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;

public class MainSystem {
	public static void mainLogic(List<Doginfo>di) {
		Scanner input = new Scanner(System.in);
		ViewLogic vl = new ViewLogic();
		QueryLogic q1 = new QueryLogic();
		Message ms = new Message();
		int select;
		boolean isRunning = true;
		while(isRunning) {
			ms.mainSystemMessage();
			try {
			select = input.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Please enter 1~3, not char");
				input.next();
				continue;
			}
			try {
			Case cs = Case.choice(select);
			switch(cs) {
			case VIEW -> vl.mainLogic(di);
			case QUERY -> q1.mainLogic(input, di);
			case EXIT ->{
				System.out.println("See you next time");
				isRunning = false;
					}
				}
			}catch(IllegalArgumentException e) {
				System.out.println("Invalid choice. Please enter a number 1~3");
			}
		}
	}
}
