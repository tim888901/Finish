package electronicShoppingMall;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Scanner;
import java.util.Map;


public class ProductSortLogic {
	public void mainLogic(List<ShoppingCart>s, List<Product>p, String typeName, Scanner i) {	
		TradLogic tl = new TradLogic();
		boolean isRunning = true;
		while(isRunning) {
			Map<String, List<Product>> sort = p.stream()
					.filter(n -> n.getType().equalsIgnoreCase(typeName))
					.collect(Collectors.groupingBy(n->n.getType()));
			sort.forEach((type, list)->{
				System.out.println("======"+type+"=====");
				list.forEach(System.out::println);
			});
			tl.mainLogic(sort, typeName, i, s);
			isRunning = false;
		}
	}
}
