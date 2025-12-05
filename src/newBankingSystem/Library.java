package newBankingSystem;
import java.util.List;

public class Library {
	public void main(List<AccountInformation>ai) {
		ai.add(new AccountInformation(20, 12345, "Test1", 100.0));
		ai.add(new AccountInformation(18, 56789, "Test2", 200.0));
	}
}
