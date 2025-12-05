package electronicShoppingMall;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
	public static void main(String[]args) {
		List<Product>p = new ArrayList<>();
		List<Members>m = new ArrayList<>();
		List<ShoppingCart>s = new ArrayList<>();
		Map<String, List<Product>>sort = new HashMap<>();
		ProductLibrary pt = new ProductLibrary();
		pt.ProductList(p);
		MenuSelect.mainLogic(p, m, s);
	}
}
