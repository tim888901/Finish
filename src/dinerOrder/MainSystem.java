package dinerOrder;
import java.util.*;

public class MainSystem {
	public void Ms(List<Menu>m, List<OrderList>o) {
		Scanner input = new Scanner(System.in);
		OrderingLogic ol = new OrderingLogic();
		ViewLogic vl = new ViewLogic();
		int choose;
		boolean run = true;
		while(run) {
			System.out.println("Welcome to Restaurant A's online ordering system:"
					+ "\n 1.Menu"
					+ "\n 2.Order meal"
					+ "\n 3.Exit");
			try {
				choose = input.nextInt();
				}catch(InputMismatchException e) {
					System.out.println("please enter number 1~5, not char");
					input.next();
					continue;
				}
			Case cs = Case.choose(choose);
		switch(cs) {
			case VIEW:
				vl.viewing(input, m);
				break;
			case ORDER:
				ol.ordering(m, o, input);
				break;
			case EXIT:
				System.out.println("We look forward to your next visit.");
				run = false;
				break;
			}
		}
	}
}
