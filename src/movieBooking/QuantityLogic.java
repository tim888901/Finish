package movieBooking;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class QuantityLogic {
	public void buyLogic(Scanner i, List<Customer>c, String movieName, List<Seats>s) {
		Messages ms = new Messages();
		BuyerInformation bi = new BuyerInformation();
		boolean isRunning = true;
		while(isRunning) {
		ms.typeMessage();
		int type;
		try {
		type = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please input number 1~4, not char");
			i.next();
			continue;
		}
		switch(type) {
		case 1 -> bi.mainLogic(i, 400, c, movieName, s);
		case 2 -> bi.mainLogic(i, 200, c, movieName, s);
		case 3 -> bi.mainLogic(i, 350, c, movieName, s);
		case 4 -> isRunning = false;
		default -> System.out.println("over range, please select 1~4");
			}
		}
	}
}