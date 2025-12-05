package breedingDogs;
import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;

public class QueryLogic {
	public void mainLogic(Scanner i, List<Doginfo>di) {
		ClassificationLogic sl = new ClassificationLogic();
		Message ms = new Message();
		boolean isRun = true;
		int choice;
		while(isRun) {
		ms.queryMessage();
		try {
		choice = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please enter number 1~5, not char");
			i.next();
			continue;
		}
		switch(choice) {
		case 1 -> sl.mainLogic(di, "Large");
		case 2 -> sl.mainLogic(di, "Medium");
		case 3 -> sl.mainLogic(di, "Small");
		case 4 ->{
			ms.newbieMessage();
			sl.mainLogic(di, "clever");
		}
		case 5 ->{
			System.out.println("Back menu");
			isRun = false;
				}
		default ->{
			System.out.println("Over range, Please enter number 1~5");
				}
			}
		}
	}
}
