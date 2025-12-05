package electronicShoppingMall;
import java.util.List;


public class CartCheck {
	public void mainLogic(List<ShoppingCart>s) {
		if(s.isEmpty()) {
			System.out.println("Your shopping cart is empty");
		}else if(!s.isEmpty()) {
			System.out.println("====your products====");
		s.forEach(n -> {
			System.out.println(n);
		});	
		}
	}
}
