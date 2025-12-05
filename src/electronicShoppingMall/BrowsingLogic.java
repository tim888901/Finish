package electronicShoppingMall;
import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class BrowsingLogic {
	public void mainLogic(List<Product>p) {
		Map<String, List<Product>>group = p.stream()
				.collect(Collectors.groupingBy(n -> n.getType()));
		group.forEach((type, list)->{
			System.out.println("=====Type:"+type+"=====");
			list.forEach(System.out::println);
		});
	}
}
