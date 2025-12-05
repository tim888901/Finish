package movieBooking;
import java.util.Scanner;
import java.util.List;
import java.util.Optional;

public class BookingLogic {
	public void mainLogic(Scanner i, List<MovieInfo>mi, List<Customer>c, List<Seats>s) {
		QuantityLogic ql = new QuantityLogic();
		SeatsSelect st = new SeatsSelect();
		boolean isRunning = true;
		while(isRunning) {
			System.out.println("Please enter the movie name you want to watch, or input b back menu");
			String movieName = i.next();
			if(!movieName.equals("b")) {
			Optional<MovieInfo>mn = mi.stream()
				.filter(n -> {
					if(n.getName().equalsIgnoreCase(movieName)) {
						if(!n.getGrading().equalsIgnoreCase("NC17")) {
							return true;
						}else if(n.getGrading().equalsIgnoreCase("NC17")) {
							System.out.println("Are you adult?(y/n)");
							String adult = i.next();
							if(adult.equals("y")) {
								return true;
							}else if(adult.equals("n")) {
								System.out.println("Sorry, minors are not permitted to watch.");
								return false;
							}
						}
					}
					return n.getName().equalsIgnoreCase(movieName);
				})
				.findFirst();
			mn.ifPresent(System.out::println);
			if(mn.isPresent()) {
				ql.buyLogic(i, c, movieName, s);
			}
			if(!mn.isPresent()) {
				System.out.println("Please enter the correct movie name and is age-appropriate.");
			   }	
			}
			if(movieName.equals("b")) {
				isRunning = false;
			}
		}
	}
}
