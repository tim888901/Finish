package electronicShoppingMall;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class IdexistLogic {
	public void mainLogic(Optional<Product>find, Scanner i, List<ShoppingCart>s, int select) {
		find.ifPresentOrElse((product)->{
			boolean isRunning = true;
			while(isRunning) {
		System.out.println("You select: "+ product.getName() +" How many do you need:");
		int quantity;
		try {
			quantity = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please input number, not char");
			i.next();
			continue;
		}
		if(quantity > product.getStock()) {
			System.out.println("Insufficient stock, There are currently "+product.getStock()+" left.");
		}else if(!(quantity > product.getStock())) {
			double sum = quantity*product.getPrice();
			System.out.println("quantity is: "+quantity+" total price is: "+sum
					+"\n Are you sure you want to add it to your cart?(y/n)");
			String confirm = i.next();
			if(confirm.equals("y")) {
				System.out.println("Successfully added to cart");
				product.reduceStock(quantity);
				s.add(new ShoppingCart(product.getName(), quantity, sum));
				isRunning = false;
			}else if(confirm.equals("n")) {
				System.out.println("trad cancel");
				isRunning = false;
				}else {
					System.out.println("Invalid input, please re-input again");
					}
				}
			}
		},()->{
			if(select == 0) {
				System.out.println("Back menu");
			}else {
				System.out.println("Invalid input");
				}
					});
				}
		}
	
