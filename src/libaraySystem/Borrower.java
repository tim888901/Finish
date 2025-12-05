package libaraySystem;

public class Borrower{
	private String name;
	private String borrowBook;
	public Borrower(String name, String borrowBook) {
		this.name = name;
		this.borrowBook = borrowBook;
	}
	public String getName() {return this.name;}
	public String getBorrowBook() {return this.borrowBook;}
	
	@Override
	public String toString() {
		return "Name: "+name+" Borrow: "+borrowBook;
	}
}
