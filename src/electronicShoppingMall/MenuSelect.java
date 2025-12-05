package electronicShoppingMall;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuSelect {
	public static void mainLogic(List<Product>p, List<Members>m, List<ShoppingCart>s) {
		Scanner input = new Scanner(System.in);
		BrowsingLogic bl = new BrowsingLogic();
		MemberCreate mc = new MemberCreate();
		CartCheck ct = new CartCheck();
		int choose;
		boolean isRunning = true;
		while(isRunning) {
		Message.topMessage();
		try {
		choose = input.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please input 1~4, not char");
			input.next();
			continue;
		}
		try {
		Case cs = Case.choice(choose);
		switch(cs){
			case BROWSING -> bl.mainLogic(p);
			case PURCHASE -> mc.mainLogic(input, m, p, s);
			case SETTLE -> ct.mainLogic(s);
			case EXIT -> isRunning = false;
				}
			}catch(IllegalArgumentException e) {
				System.out.println("Invalid choice. Please enter a number 1~4");
				}
		}
	}
}
