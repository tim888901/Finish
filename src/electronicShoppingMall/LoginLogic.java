package electronicShoppingMall;
import java.util.Optional;
import java.util.Scanner;
import java.util.List;


public class LoginLogic {
	public static void logIn(Scanner i, List<Members>m, List<Product>p, List<ShoppingCart>s) {
		ShoppingLogic sl = new ShoppingLogic();
		String account;
		String password;
		System.out.println("Please input your account, If "
				+ "you are not already a member, please join first, input b back");
		account = i.next();
		if(account.equals("b")) {	
			System.out.println("Back menu");
		}else if(!account.equals("b")) {
		System.out.println("your password:");
		password = i.next();
		Optional<Members>find = m.stream()
				.filter(n->(n.getAccount().equals(account)&&n.getPassword().equals(password)))
				.findFirst();
		find.ifPresentOrElse((member)->{
			System.out.println("Login success, welcome "+member.getName());
			sl.mainLogic(member.getName(), i, p, s);
		}, ()->{
			System.out.println("Sorry, input error please try again");
		}
				);
		}
	}
}
