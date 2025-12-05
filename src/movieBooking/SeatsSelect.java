package movieBooking;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.Map;
import java.util.Optional;
import java.util.stream.*;
public class SeatsSelect {
	public void mainLogic(List<Seats>s, Scanner i, int quantity) {
		boolean run = true;
		int count = 0;
		while(run) {
		System.out.println("Please select your desired seat,"
				+ "\n ======List of seats that have been reserved so far====== ");
		Map<String, List<Seats>>group = s.stream()
				.collect(Collectors.groupingBy(n -> n.getArea()));
		group.forEach((area, list)->{
			System.out.println("=====area:"+area+"=====");
			list.forEach(n->{
				System.out.println("number: "+n.getNumber());
			});
		});
			System.out.println("You can choose seats other than those listed, Please select the area first:"
					+ "\n (We have three areas of A,B,C, please input A B C to select)");
			String area = i.next();
			System.out.println("next select seat number:"
					+ "\n (We had 10 seats to choose from, please input 1~10 to select)");
			int number;
			try {
				number = i.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Please input number 1~10, not char");
				i.next();
				continue;
			}
					Optional<Seats>find = s.stream()
							.filter(n -> (n.getArea().equals(area)&&(n.getNumber()==number)))
							.findAny();
					if(!area.equals("A")&&!area.equals("B")&&!area.equals("C")) {
						System.out.println("Over range, please input range A~C");
					}
					if(number>10 || number<1) {
						System.out.println("Over range, please input ragnge 1~10");
					}
					if(find.isPresent()) {
						System.out.println("Sorry, this spot has been reserved. please select again");
					}
					if(!find.isPresent()) {
						System.out.println("Booking successful, your seat area: "+area+" number: "
								+ number);
						s.add(new Seats(area, number));
						count++;
					}
					if(count >= quantity) {
						run = false;
					}
			}
		}
	}

