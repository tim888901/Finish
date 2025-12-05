package bookkeeping;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;

public class MainSelect {
	public static void mainLogic(List<SystemFields>s, LocalDate date) {
		DataSorting ds = new DataSorting();
		AccountingLogic al = new AccountingLogic();
		Scanner input = new Scanner(System.in);
		boolean isRunning = true;
		while(isRunning) {
			int select;
			Message.MainSeletTop();
			try {
				select = input.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Please input corrcet number, not char");
				input.next();
				continue;
			}
			try {
			Case c = Case.choice(select);
			switch(c) {
			case ACCOUNTING -> al.mainLogic(input, s, date);
			case HISTORY -> ds.mainLogic(s);
			case EXIT -> isRunning = false;
				}
			}catch(IllegalArgumentException e){
				System.out.println("Please input range 1~3");
				}
		}
	}
}
