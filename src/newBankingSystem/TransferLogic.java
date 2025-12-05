package newBankingSystem;
import java.util.List;
import java.util.Scanner;
import newBankingSystem.MaximumException;

public class TransferLogic {
	public void mainLogic(AccountInformation a, List<Transfer>t, Scanner i) {
		int accountId;
		double price;
		int back = 0;
		double sum;
		int limite = 10000;
		boolean running = true;
		while(running) {
		System.out.println("Please enter the other party's accountId. or enter 0 to back menu");
		accountId = i.nextInt();
		if(!(accountId == back)) {
			System.out.println("Please enter the amount; the maximum is 10,000.");
			price = i.nextDouble();
			try {
				if(price > limite) throw new MaximumException("error");
			}catch(MaximumException e) {
				System.out.println("over default price");
				break;
			}
			try {
				if(price > a.getBalance())throw new InsufficientException();
			}catch(InsufficientException e) {
				break;
			}
			System.out.println("Remittance successful");
			sum = (a.getBalance()-price);
			System.out.println("your balance: "+sum);
			a.setBalance(sum);
			running = false;
			t.add(new Transfer(accountId, price));
		}if(accountId == back) {
			System.out.println("back to menu");
			running = false;
			}
		}
	}
}
