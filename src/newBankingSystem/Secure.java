package newBankingSystem;
import java.util.List;
import java.util.Scanner;

public class Secure {
	public void accountAndpassword(Scanner i, List<AccountCreat>ac, int Id) {
		System.out.println("Next, create a accountNumbers:");
		String account = i.next();
		System.out.println("Password:");
		String password = i.next();
		System.out.println("Creation completed");
		ac.add(new AccountCreat(Id, account, password));
	}
}
