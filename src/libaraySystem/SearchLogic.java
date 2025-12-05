package libaraySystem;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;


public class SearchLogic {
	public void searchlogic(List<BooksInfo>books, List<Borrower>b, String name, int input, Scanner i) {
		Confirmation cm = new Confirmation();
		Optional<BooksInfo>search = books.stream()
				.filter(n -> n.getId()==input)
				.findFirst();
		search.ifPresentOrElse((exist)->{
			if(exist.getState().equals("borrowed")) {
				System.out.println("This book has been borrowed.");
			}else if(exist.getState().equals("unborrowed")) {
			System.out.println("Book information: "+exist+
					"\n Are you sure you want to borrow it?(y/n");
			cm.mainLogic(i, b, name, exist);
		}
			}, ()->{
			System.out.println("Sorry, this library does not have this book, re-search again please");
		});
	}
}
