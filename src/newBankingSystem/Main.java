package newBankingSystem;
import java.util.List;
import java.util.ArrayList;

public class Main {
	public static void main(String[]args){
		List<AccountInformation>ai = new ArrayList<>();
		List<AccountCreat>ac = new ArrayList<>();
		List<Transfer>t = new ArrayList<>();
		Library lb = new Library();
		lb.main(ai);
		Pack p = new Pack("Topname", ai);
		Writer.toJson(p);
		Writer.printJson(ai);
		TransactionSystem.mainLogic(ac, ai, t);
	}
}
