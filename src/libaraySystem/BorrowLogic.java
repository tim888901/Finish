package libaraySystem;
import java.util.List;
import java.util.Scanner;

public class BorrowLogic {
	public void mainLogic(List<BooksInfo>books, List<Borrower>b, Scanner i, String name) {
		AllbooksView ab = new AllbooksView();
		SearchLogic sl = new SearchLogic();
		int back = 0;
		boolean isRunning = true;
		while(isRunning) {
			int search;	
			ab.view(books);
			Message.BorrowTop();
			search = i.nextInt();
			if(search == back) {
				isRunning = false;
			}else {
			sl.searchlogic(books, b, name, search, i);
			}
		}
	}	
}
