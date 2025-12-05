package bankingSystem;
import java.util.Scanner;
import java.util.List;

public class QueryLogic {
	public void mainLogic(Scanner i, List<DepositorInfo>di) {
		int count = 0;
		boolean run5 = true;
		while(run5) {
		if(count < 4) {
		System.out.println("input Administrator id:");
		String id = i.next();
		if(!id.equals("a12345")) {
			count++ ;
			System.out.println("please re-entry,"+(4 - count)+"chances left");
			continue;
				}if(id.equals("a12345")) {
					System.out.println("all info");
					Writer.printJson(di);
					break;
				}
			}if(count >= 4) {
				System.out.println("please try again later");
				break;
			}
		}
	}
}
