package newBankingSystem;
import java.util.Scanner;
import java.util.List;
public class LoginLogic {
	public void login(Scanner i, List<AccountCreat>ac, List<AccountInformation>ai, List<Transfer>t) {
		FunctionLogic fl = new FunctionLogic();
		boolean find = false;
		boolean isRunning = true;
		while(isRunning) {
		System.out.println("Please input your account numbers:");
		String accountNumber = i.next();
		System.out.println("Please input your password:");
		String password = i.next();
		for(AccountCreat a : ac) {
			if(a.getAccountNumber().equalsIgnoreCase(accountNumber)) {
				find = true;
				if(a.getPassWord().equalsIgnoreCase(password)) {
					System.out.println("Login success");
					System.out.println("your AccountId: "+a.getAccountId());
					int contain = a.getAccountId();
					fl.mainLogic(i, ai, ac, t, contain);
					find = true;
				}
			}
		}if(!find) {
			System.out.println("Sorry, we did not receive your information. Please try again.");
			}
		}
	}
}
