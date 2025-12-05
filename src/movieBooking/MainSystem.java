package movieBooking;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MainSystem {
	public static void mainLogic(List<MovieInfo>mi, List<Customer>c, List<Seats>s) {
		Scanner input = new Scanner(System.in);
		ViewLogic vl = new ViewLogic();
		BookingLogic bl = new BookingLogic();
		AdministratorLogic a1 = new AdministratorLogic();
		Messages ms = new Messages();
		int select;
		boolean isRunning = true;
		while(isRunning) {
			ms.topMessage();
			try {
			select = input.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Please input number 1~4, not char");
				input.next();
				continue;
			}
			try {
			Case ca = Case.choice(select);
			switch(ca) {
			case VIEW -> vl.mainLogic(mi);
			case BOOKING -> bl.mainLogic(input, mi, c, s);
			case ADMINISTRATOR -> a1.mainLogic(input, c);
			case EXIT -> isRunning = false;
				}
			}catch(IllegalArgumentException e){
				System.out.println("Please input range 1~4");
				}
			}
		}
	}
