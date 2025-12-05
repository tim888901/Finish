package bankingSystem;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;

public class TransactionLogic {
	public void mainLogic(Scanner i, List<DepositorInfo>d, String info, List<Record>rc) {
		TransactionSecondcase ts = new TransactionSecondcase();
		History hy = new History();
		BalanceInfo bi = new BalanceInfo();
		MenuMessage m1 = new MenuMessage ();
		int select;
		boolean run4 = true;
		while(run4) {
			boolean find = false;
			m1.Loginmessage();
		try {
		select = i.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Please enter number 1~3 not char");
			i.next();
			continue;
		}
		for(DepositorInfo de : d) {
			if(de.getName().equalsIgnoreCase(info)) {
		switch(select) {
		case 1 -> {
			bi.mainLogic(de);
			find = true;
		}
		case 2 -> {
			ts.mainLogic(i, de, find, rc, info);
			find = true;
		}
		case 3 -> {
			hy.mainLogic(rc, info);
			find = true;
		}
		case 4 ->{
			System.out.println("-----Back menu-----");
			run4 = false;
		}
		default ->System.out.println("!!Over range, Please re-entry again!!");
						}
					}
				}if(!find) {
					System.out.println("Sorry, your account was not found.");
				}
			}
		}
	}

