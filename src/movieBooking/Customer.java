package movieBooking;

public class Customer {
	private String name;
	private String gender;
	private String movieName;
	private int totalPrice;
	public Customer(String name, String gender, String movieName, int totalPrice) {
		this.name = name;
		this.gender = gender;
		this.movieName = movieName;
		this.totalPrice = totalPrice;
	}
	public String getName() {return this.name;}
	public String getGender() {return this.gender;}
	public String getMovieName() {return this.movieName;}
	public int getTotalPrice() {return this.totalPrice;}
	@Override
	public String toString() {
		return "name: "+ name +" gender: "+gender+" movieName: "+movieName+" totalPrice: "+totalPrice;
	}
}
