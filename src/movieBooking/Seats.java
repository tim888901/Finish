package movieBooking;

public class Seats {
	private String area;
	private int number;
	public Seats(String area, int number) {
		this.area = area;
		this.number = number;
	}
	public String getArea() {return this.area;}
	public int getNumber() {return this.number;}
	
	@Override
	public String toString() {
		return "area: "+area+" number: "+number;
	}
}