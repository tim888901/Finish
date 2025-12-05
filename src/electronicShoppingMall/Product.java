package electronicShoppingMall;

public class Product {
	private int id;
	private String type;
	private String name;
	private double price;
	private int stock;
	public Product(int id, String type, String name, double price, int stock) {
		this.id = id;
		this.type = type;
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	public int getId() {return this.id;}
	public String getType() {return this.type;}
	public String getName() {return this.name;}
	public double getPrice() {return this.price;}
	public int getStock() {return this.stock;}
	public int reduceStock(int reduce) {return this.stock -= reduce;}
	
	@Override
	public String toString() {
		return "Id: "+id +" Type: "+type+" Name: "+name+" Price: "+price+" Stock: "+stock;
	}
}
