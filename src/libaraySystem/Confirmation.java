package libaraySystem;
import java.util.List;
import java.util.Scanner;

public class Confirmation {
	public void mainLogic(Scanner i, List<Borrower>b, String name, BooksInfo exist) {
		String confirm = i.next();
		switch(confirm) {
		case "y"-> {
			System.out.println("Borrowing successfully");
			exist.ChangeState();
			b.add(new Borrower(name, exist.getBookName()));
			}
		case "n"-> System.out.println("Borrowing cancel");
		default -> System.out.println("Invaild input");
		}
	}
}
