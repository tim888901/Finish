package bankingSystem;
import java.util.List;
import java.util.Scanner;

public class LoginLogic {
	public void mainLogic(Scanner i, List<Registering>r, List<DepositorInfo>d, List<Record>rc) {
		TransactionLogic tl = new TransactionLogic();
		boolean run3 = true;
		boolean find  = false;
		while(run3) {
		System.out.println("Please enter account number:");
		String account = i.next();
		for(Registering re : r) {
			if(re.getAccount().equalsIgnoreCase(account)) {
				find = true;
				System.out.println("Please enter account password:");
				String password = i.next();
				if(re.getPassword().equalsIgnoreCase(password)) {
					find = true;
					System.out.println("welcome "+re.getName());
					tl.mainLogic(i, d, re.getName(), rc);
					run3 = false;
					}
				}
			}if(!find) {
				System.out.println("Sorry, your information was not found. Please re-enter.");
			}
		}
	}
}
