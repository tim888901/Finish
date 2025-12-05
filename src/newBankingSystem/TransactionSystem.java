package newBankingSystem;
import java.util.List;
import java.util.Scanner;

public class TransactionSystem {
	public static void mainLogic(List<AccountCreat>ac, List<AccountInformation>ai, List<Transfer>t) {
		CreatingLogic cl = new CreatingLogic();
		LoginLogic l1 = new LoginLogic();
		Message ms = new Message();
		Scanner input = new Scanner(System.in);
		int select;
		boolean isRunning = true;
		while(isRunning) {
			ms.topMessage();
				select = input.nextInt();
				Case c = Case.choice(select);
				switch(c) {
				case CREATING -> cl.mainLogic(ac, ai, input);
				case FUNCITONS -> l1.login(input, ac, ai, t);
				}
		}
	}
}
