package electronicShoppingMall;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;

public class MemberCreate {
	public void mainLogic(Scanner i, List<Members>m, List<Product>p, List<ShoppingCart>s) {
		int select;
		boolean isRunning = true;
		while(isRunning) {
		Message.createMessage();
		try {
		select = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please input number 1~3, not char");
			i.next();
			continue;
		}
		switch(select) {
		case 1 ->SignUpLogic.signUp(i, m);
		case 2 ->{
			LoginLogic.logIn(i, m, p, s);
			isRunning = false;
			}
		case 3 -> isRunning = false;
		default -> System.out.println("Invalid input");
				}
			}
		}
	}
