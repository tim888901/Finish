package movieBooking;
import java.util.Scanner;

public class MealAdd {
	public int Add(Scanner i) {
		boolean run = true;
		int sum;
		int total = 0;
		while(run) {
		System.out.println("===Meal Select===(Please enter 5 to indicate the end of your order.)");
		int select = i.nextInt();
		if(select == 5) {
			run = false;
			System.out.println("Calculating...");
			break;
		}
		System.out.println("===input quantity===");
		int quantity = i.nextInt();
		sum = switch(select) {
		case 1 -> quantity*100;
		case 2 -> quantity*150;
		case 3, 4 -> quantity*80;
		default -> {
			yield 0;
		}
			};
			total += sum;
		}
		return total;
	}
}
