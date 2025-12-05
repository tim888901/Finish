package newBankingSystem;
import java.util.List;

public class BalanceLogic {
	public void mainLogic(List<AccountInformation>ai, int Id) {
		boolean find = false;
		for(AccountInformation a : ai) {
			if(a.getAccountId() == Id) {
				System.out.println("Name: "+a.getName()+
									"\n Balance: "+a.getBalance());
				find = true;
			}
		}if(!find) {
			System.out.println("Sorry, we do not have your information.");
		}
	}
}
