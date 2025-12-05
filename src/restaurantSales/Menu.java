package restaurantSales;

public class Menu {
	private String name;
	private int price;
	public Menu(){
		
	}
	public Menu(String name, int price) {
		this.name = name;
		this.price = price;
	}
	public String getName() {return this.name;}
	public int getPrice() {return this.price;}
}
