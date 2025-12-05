package libaraySystem;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[]args) {
		List<BooksInfo>allBooks = new ArrayList<>();
		List<PassWord>p = new ArrayList<>();
		List<Borrower>b = new ArrayList<>();
		Bookshelf bs = new Bookshelf();
		bs.allBooks(allBooks);
		MainMenu.mainLogic(p, allBooks, b);
	}
}
