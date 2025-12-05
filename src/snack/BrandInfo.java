package snack;

public class BrandInfo {
	private String name;
	private int price;
	private String popularity;
	public BrandInfo() {};
	public BrandInfo(String name, int price, String popularity) {
		this.name = name;
		this.price = price;
		this.popularity = popularity;
	}
	public String getName() {return this.name;}
	public int getPrice() {return this.price;}
	public String getPopularity() {return this.popularity;}
}
