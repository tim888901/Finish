package libaraySystem;
import java.util.List;

public class Bookshelf {
	public List<BooksInfo>allBooks(List<BooksInfo>b){
		b.add(new BooksInfo("science", "Moonfall", 88831, "unborrowed"));
		b.add(new BooksInfo("science", "ChemicalFormula", 23193, "unborrowed"));
		b.add(new BooksInfo("science", "FireInfo", 33231, "borrowed"));
		b.add(new BooksInfo("science", "ElementTable", 90991, "borrowed"));
		b.add(new BooksInfo("pet", "Petcooking", 12342, "unborrowed"));
		b.add(new BooksInfo("pet", "HappyDairy", 42231, "borrowed"));
		b.add(new BooksInfo("pet", "PetNovice", 31231, "unborrowed"));
		b.add(new BooksInfo("pet", "LoveDog", 12831, "borrowed"));
		b.add(new BooksInfo("religion", "Buddhism", 68716, "unborrowed"));
		b.add(new BooksInfo("religion", "Scriptures", 77731, "unborrowed"));
		b.add(new BooksInfo("religion", "Reincarnation", 10835, "unborrowed"));
		b.add(new BooksInfo("recipe", "MyLunchBox", 99075, "borrowed"));
		b.add(new BooksInfo("recipe", "CookingMama", 34831, "borrowed"));
		b.add(new BooksInfo("recipe", "DinerTable", 12112, "unborrowed"));
		b.add(new BooksInfo("program", "EasyLearnJava", 10101, "unborrowed"));
		b.add(new BooksInfo("program", "EasyLearnPython", 10001, "unborrowed"));
		return b;
	}
}
