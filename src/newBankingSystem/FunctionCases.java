package newBankingSystem;
import java.util.List;
import java.util.Scanner;

public class FunctionCases {
	public void firstCase(AccountInformation a) {
		System.out.println("======your info======"
				+ "\n Your name: "+a.getName()
				+ "\n Your balace: "+a.getBalance()
				+ "\n=====================");
	}
	public void secondCase(AccountInformation a, String select, Scanner i) {
		AmountChanges ac = new AmountChanges();
		ac.mainLogic(a, select, i);
	}
	public void transferCase(AccountInformation a, List<Transfer>t, Scanner i) {
		TransferLogic tl = new TransferLogic();
		tl.mainLogic(a, t, i);
	}
}
