package electronicShoppingMall;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class TradLogic {
	public void mainLogic(Map<String, List<Product>> sort, String typeName, Scanner i, List<ShoppingCart>s) {
		IdexistLogic it = new IdexistLogic();
		Optional<List<Product>>pd = Optional.ofNullable(sort.get(typeName));
		pd.ifPresent(pdlist->{	
			boolean isRunning = true;
			while(isRunning) {
			Message.tradLogicTopMessage();
				int select;
			try {
				select = i.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Please input id number, not char.");
				i.next();
				continue;
			}
			Optional<Product>find = pdlist.stream()
					.filter(n -> n.getId() == select)
					.findFirst();
					it.mainLogic(find, i, s, select);
					isRunning = false;
				}
			});
	}
}