package electronicShoppingMall;
import java.util.List;

public class ProductLibrary {
	public void ProductList(List<Product>p) {
		p.add(new Product(1,"3C", "fastCharger", 200, 20));
		p.add(new Product(2,"3C", "standardCharger", 100, 20));
		p.add(new Product(3,"3C", "ChargingCable", 100, 50));
		p.add(new Product(4,"3C", "flashDriver", 200, 100));
		p.add(new Product(5,"3C", "harddisk", 2000, 10));
		p.add(new Product(1,"Documents", "stationeryComboPack", 100, 10));
		p.add(new Product(2,"Documents", "notepad", 100, 20));
		p.add(new Product(3,"Documents", "paintedComboPack", 200, 20));
		p.add(new Product(4,"Documents", "dictionary", 200, 10));
		p.add(new Product(1,"Hardware", "basicToolBox", 1200, 50));
		p.add(new Product(2,"Hardware", "Faucet", 200, 20));
		p.add(new Product(3,"Hardware", "Bearing", 50, 100));
		p.add(new Product(1,"Pet", "leash", 100, 20));
		p.add(new Product(2,"Pet", "petBowl", 200, 10));
		p.add(new Product(3,"Pet", "fodder(1kg)", 250, 20));
		p.add(new Product(4,"Pet", "fodder(2kg)", 500, 20));
	}
}
