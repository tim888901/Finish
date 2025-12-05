package dinerOrder;

public class OrderList {
	private String item;
	private int quantity;
	private int oprice;
	public OrderList(String item, int quantity, int oprice) {
		this.item = item;
		this.quantity = quantity;
		this.oprice = oprice;
	}
	public String getItem() {return this.item;}
	public int getQuantity() {return this.quantity;}
	public int getOprice() {return this.oprice;}
	
	@Override
	public String toString() {
		return "itemName: "+ item + " quantity: "+ quantity +" price: "+ oprice;
	}
}
