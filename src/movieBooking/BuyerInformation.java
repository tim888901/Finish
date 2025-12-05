package movieBooking;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;

public class BuyerInformation {
	public void mainLogic(Scanner i, int price, List<Customer>c, String movieName, List<Seats>s) {
		BasicInformation bi = new BasicInformation();
		SeatsSelect st = new SeatsSelect();
		int limit = 10;
		int quantity;
		int sum;
		boolean isRunning = true;
		while(isRunning) {
		System.out.println("How many tickets are needed?(Maximum 10 tickets)");
		try {
		quantity = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please input 1~10, not char");
			i.next();
			continue;
		}
		if(quantity <= limit) {
			sum = (quantity*price);
			System.out.println("Current total amount: "+sum);
			bi.mainLogic(i, sum, c, movieName);
			st.mainLogic(s, i, quantity);
			isRunning = false;
		}else if(quantity > limit) {
			System.out.println("over limit(Maximum 10 tickets)");
			}else {
				System.out.println("Please input range 1~10");
			}
		}
	}
}
