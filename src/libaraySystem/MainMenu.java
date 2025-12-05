package libaraySystem;
import java.util.List;
import java.util.Scanner;

public class MainMenu {
	public static void mainLogic(List<PassWord>p, List<BooksInfo>books, List<Borrower>b) {
		SignUpLogic singup = new SignUpLogic();
		LoginLogic login = new LoginLogic();
		Scanner input = new Scanner(System.in);
		int select;
		boolean isRunning = true;
		while(isRunning) {
		Message.mainMenuTop();
		select = input.nextInt();
		Case c = Case.choice(select);
		switch(c) {
		case SINGUP -> singup.mainLogic(input, p);
		case BORROW -> login.mainLogic(p, books, b, input);
		 
			}
		}
	}
}
