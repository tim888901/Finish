package movieBooking;
import java.util.Scanner;
import java.util.List;

public class BasicInformation {
	public void mainLogic(Scanner i, int totalPrice, List<Customer>c, String movieName) {
		Messages m = new Messages();
		MealAdd ma = new MealAdd();
		String gender;
		String meal;
		boolean run = true;
		while(run) {
		System.out.println("next tell me your Name:");
			String name = i.next();
		System.out.println("your gender please");
		gender = i.next();
		if(gender.equalsIgnoreCase("male")) {
			System.out.println("Hello Mr. "+name);
		}else if(gender.equalsIgnoreCase("female")) {
			System.out.println("Hello Miss "+name);
		}
		System.out.println("Would you like to order additional meals?(y/n)");
		meal = i.next();
		if(meal.equals("y")) {
			m.mealMessage();
			int MealPrice = ma.Add(i);
			System.out.println("Total price: "+(MealPrice+totalPrice));
			c.add(new Customer(name, gender, movieName, (MealPrice+totalPrice)));
			run = false;
		}
		if(meal.equals("n")) {
		System.out.println("Total price: "+totalPrice);
		c.add(new Customer(name, gender, movieName, totalPrice));
		run = false;
			}
		}
	}
}
