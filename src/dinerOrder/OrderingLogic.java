package dinerOrder;
import java.util.*;

public class OrderingLogic {
	public void ordering(List<Menu>m, List<OrderList>o, Scanner i) {
		boolean run3 = true;
		int sum = 0;
		int quantity = 0;
		String send;
		while(run3) {
		boolean find = false;
		System.out.println("What would you like to order?"
				+ "\n Please tell me the items:");
		String itemName = i.next();
		for(Menu menu : m) {
			if(menu.getName().contains(itemName)) {
				System.out.println("How many meals are needed?:");
				try {
				quantity = i.nextInt();
				}catch(InputMismatchException e) {
					System.out.println("Please enter the correct quantity");
					i.next();
					continue;
				}
				if(quantity < 1) {
					System.out.println("Please order at least one item, and the quantity cannot be negative.");
					continue;
				}
				System.out.println(quantity +" "+ itemName +" right?");
				int total = (quantity * menu.getPrice());
				sum += total;
				o.add(new OrderList(itemName, quantity, total));
				find = true;
				System.out.println("order more?(y/n)");
				
				send = i.next().toLowerCase();
				if(!send.equals("y")&& !send.equals("n")) {
					System.out.println("Please enter y or n only.");
					continue;
				}
				if(send.equals("y")) {continue;}
				else if(send.equals("n")) {
					System.out.println("Please confirm all your meals.");
					System.out.println("-----------------------------");
					for(OrderList od : o) {
						System.out.println(od);
						}
					System.out.println("-----------------------------");
					System.out.println("Total price: "+sum);
					run3 = false;
					}
				}
			}
				System.out.println("Thank you for your order.");
		if(!find) {
				System.out.println("Sorry, we do not have this item. Please enter it again.");
				}
			}
		}
	}
