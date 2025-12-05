package electronicShoppingMall;

public class Message {
	public static void topMessage() {
		System.out.println("Welcome to our online e-commerce store"
				+ "\n 1.Product browsing"
				+ "\n 2.Enter the mall"
				+ "\n 3.Settle"
				+ "\n 4.Exit");
	}
	public static void createMessage() {
		System.out.println("Are you already a member of us?(If not, enter 1)"
				+ "\n 1. Sign up"
				+ "\n 2. Log in"
				+ "\n 3. Exit");
	}
	public static void shoppingMessage() {
		System.out.println("=====Products====="
				+ "\n 1.3C"
				+ "\n 2.Documents"
				+ "\n 3.Hardware"
				+ "\n 4.Pet"
				+ "\n 5.Exit");
	}
	public static void tradLogicTopMessage() {
		System.out.println("Please input product Id number, "
				+ "\n If the ID number is outside the range,"
				+ " it will be considered an invalid input. Please enter it again."
				+ "\n or input 0, to back menu");
	}
}
