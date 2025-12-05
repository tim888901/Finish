package electronicShoppingMall;

public class ShoppingCart {
	private String name;
	private int quantity;
	private double totalPrice;
	public ShoppingCart(String name, int quantity, double totalPrice) {
		this.name = name;
		this.quantity = quantity;
		this.totalPrice = totalPrice;
	}
	public String getName() {return this.name;}
	public int getQuantity() {return this.quantity;}
	public double getTotalPricee() {return this.totalPrice;}
	
	@Override
	public String toString() {
		return "Product name: "+name+" quantity: "+quantity+" totalPrice: "+totalPrice;
	}
}
