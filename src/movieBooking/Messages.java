package movieBooking;

public class Messages {
	public void topMessage() {
		System.out.println("Welcome to the movie reservation system"
				+ "\n 1.View all movies"
				+ "\n 2.Booking"
				+ "\n 3.Administrator system(Administrator only)"
				+ "\n 4.Exit");
	}
	public void typeMessage() {
		System.out.println("Please select ticket type"
				+ "\n 1.general price:400"
				+ "\n 2.elderly price:200"
				+ "\n 3.student price:350"
				+ "\n 4.back to menu");
	}
	public void mealMessage() {
		System.out.println("======menu======"
				+ "\n 1. Sweet Popcorn price:100"
				+ "\n 2. Hot dog price:150"
				+ "\n 3. Coke price:80"
				+ "\n 4. Orange juice:80"
				+ "\n 5. settle");
	}
}
