package libaraySystem;

public class Message {
	public static void mainMenuTop() {
		System.out.println("Welcome to Good book library Online book borrowing system,"
				+ "\n 1.Sign Up"
				+ "\n 2.Borrow"
				+ "\n 3.Administrator system"
				+ "\n 4.Exit");
	}
	public static void loginTop() {
		System.out.println("=====Welcome to the book borrowing system====="
				+ "\n Please enter y if you need to borrow a book."
				+ "\n Or enter 'b' to return to the menu." );
	}
	public static void loginMid() {
		System.out.println("Please log in with your password,"
				+ "\nto proceed with the book borrowing process.");
	}
	public static void loginBottom() {
		System.out.println("input y or b, to carry out the correct process,"
				+ "\n Please input again");
	}
	public static void BorrowTop() {
		System.out.println("Please enter the book's ID to begin the borrowing process."
				+ "\n For example: 12345, or input 0 to back menu");
	}
}
