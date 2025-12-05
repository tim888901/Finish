package bankingSystem;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class TransactionSecondcase {
	public void mainLogic(Scanner i, DepositorInfo de, boolean find, List<Record>rc, String info) {
		double price;
		double sum;
		boolean Case2run = true;
		InsufficientBalanceException ie = new InsufficientBalanceException("Insufficient balance");
		while(Case2run) {
		System.out.println("deposit or Withdraw money? please enter d of w:");
		String choice = i.next();
		if(choice.equals("d")) {
		System.out.println("How much money Deposit do you want?");
		try {
		price = i.nextDouble();
		}catch(InputMismatchException e) {
			System.out.println("Please enter the correct amount");
			i.next();
			continue;
		}
		sum = (price + de.getPrice());
		rc.add(new Record(info, "Deposit", price));
		System.out.println("Deposit successful. Your current balance is: "+ sum);
		de.setPrice(sum);
		find = true;
		Case2run = false;
		}else if(choice.equals("w")) {
			System.out.println("How much money do you want to withdraw?");
			try {
			price = i.nextDouble();
			}catch(InputMismatchException e) {
				System.out.println("Please enter the correct amount");
				i.next();
				continue;
			}
			if(price > de.getPrice()) {
				System.out.println(ie);
				find = true;
				continue;
			}if(price <= de.getPrice()) {
				sum = (de.getPrice()-price);
				System.out.println("Withdraw successful. Your current balance is: "+ sum);
				de.setPrice(sum);
				rc.add(new Record(info, "Withdraw", price));
			}
			find = true;
			Case2run = false;
		}else {
			System.out.println("Input error, please enter d or w");
			continue;
			}
		}
	}
}
