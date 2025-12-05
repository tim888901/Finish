package newBankingSystem;
import java.util.List;
import java.util.Scanner;

public class CreatingLogic {
	public void mainLogic(List<AccountCreat>ac, List<AccountInformation>ai, Scanner i) {
		Secure sc = new Secure();
		boolean isRunning = true;
		int underage = 17;
		while(isRunning) {
			System.out.println("Please enter your age: ");
			int age = i.nextInt();
			if(age <= underage) {
				System.out.println("Sorry, underage Unable to create account");
				isRunning = false;
			}
			if(!(age <= underage)) {
			System.out.println("Please enter some numbers to creat your accountId:");
			int accountId = i.nextInt();
			System.out.println("Please enter your name:");
			String name = i.next();
			System.out.println("Once the establishment is completed,"
					+ "\n you must deposit NT$100 for the first time, thank you for your cooperation");
			ai.add(new AccountInformation(age, accountId, name, 100));
			sc.accountAndpassword(i, ac, accountId);
			isRunning = false;
			}
		}
	}
}
