package electronicShoppingMall;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;


public class ShoppingLogic {
	public void mainLogic(String name, Scanner i, List<Product>p, List<ShoppingCart>s) {
		ProductSortLogic ps = new ProductSortLogic();
		boolean isRunning = true;
		int select;
		System.out.println("Hello, "+name+" What do I want to buy today?");
		while(isRunning) {
		Message.shoppingMessage();
		try {
			select = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please input number 1~5, not char");
			i.next();
			continue;
		}
		switch(select) {
		case 1 -> ps.mainLogic(s, p, "3C", i);
		case 2 -> ps.mainLogic(s, p, "Documents", i);
		case 3 -> ps.mainLogic(s, p, "Hardware", i);
		case 4 -> ps.mainLogic(s, p, "Pet", i);
		case 5 -> isRunning = false;
		default -> System.out.println("Over range, please select number 1~4");
			}
		}
	}
}
