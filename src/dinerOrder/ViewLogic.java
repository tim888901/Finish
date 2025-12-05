package dinerOrder;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;

public class ViewLogic {
	public void viewing(Scanner i, List<Menu>m) {
		boolean run2 = true;
		int select;
		while(run2) {
		System.out.println("welcome to menu:"
				+ "\n 1.beef"
				+ "\n 2.seafood"
				+ "\n 3.pork"
				+ "\n 4.mutton"
				+ "\n 5.back Main menu");
		try {
		select = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("please enter number 1~5, not char");
			i.next();
			continue;
		}
		switch(select) {
		case 1:
			Writer.printJson(m, "beef");
			break;
		case 2:
			Writer.printJson(m, "seafood");
			break;
		case 3:
			Writer.printJson(m, "pork");
			break;
		case 4:
			Writer.printJson(m, "mutton");
			break;
		case 5:
			run2 = false;
			break;
		default:
			System.out.println("unknow error");
			break;
			}
		}
	}
}
