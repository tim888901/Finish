package libaraySystem;

public class BooksInfo {
	private String type;
	private String bookName;
	private int id;
	private String state;
	public BooksInfo(String type, String bookName, int id, String state) {
		this.type = type;
		this.bookName = bookName;
		this.id = id;
		this.state = state;
	}
	public String getType() {return this.type;}
	public String getBookName() {return this.bookName;}
	public int getId() {return this.id;}
	public String getState() {return this.state;}
	public void ChangeState() {
		if(state.equals("borrowed")) {
		state = "unborrowed";
	}else if(state.equals("unborrowed")) {
		state = "borrowed";
	}};
	@Override
	public String toString() {
		return "Type: "+type+" BookName: "+bookName+" Id: "+id+" state: "+state;
		}
}
