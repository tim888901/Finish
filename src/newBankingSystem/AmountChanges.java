package newBankingSystem;
import java.util.Scanner;
import newBankingSystem.InsufficientException;

public class AmountChanges {
	public void mainLogic(AccountInformation a, String select, Scanner i) {
		double sum = 0;
		System.out.println("How much money do you want to "+select+" ?"
				+ "\n or input 0 to back menu");
		double Change = i.nextDouble();
		if(!(Change == 0)) {
			System.out.println("total: "+Change);
			switch(select) {
			case "deposit"->{
			 sum = (Change + a.getBalance());
			 a.setBalance(sum);
			 System.out.println("your balance: "+sum);
				}
			case "withdraw"-> {
			try {
			 sum = (a.getBalance()-Change);
			 if(Change > a.getBalance()) throw new InsufficientException();
			}catch(InsufficientException e) {
				break;
			}
			 a.setBalance(sum);
			 System.out.println("your balance: "+sum);
			 }
			default -> System.out.println("unkown error");
			 }
		}else if(Change == 0) {
			System.out.println("back to menu");
		}
	}
}
