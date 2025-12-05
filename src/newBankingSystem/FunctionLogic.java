package newBankingSystem;
import java.util.Scanner;
import java.util.List;

public class FunctionLogic {
	public void mainLogic(Scanner i, List<AccountInformation>ai, List<AccountCreat>ac, List<Transfer>t, int Id) {
		Message ms = new Message();
		FunctionCases fc = new FunctionCases();
		int select;
		boolean isRunning = true;
		boolean find = false;
		while(isRunning) {
		for(AccountInformation a : ai) {
			if(a.getAccountId()==Id) {
				System.out.println("welcome: "+a.getName());
				find = true;
				ms.functionsMessage();
				select = i.nextInt();
				switch(select) {
				case 1 -> {
					fc.firstCase(a);
					find = true;
					}
				case 2 -> {
					fc.secondCase(a, "deposit", i);
					find = true;
					}
				case 3 -> {
					fc.secondCase(a, "withdraw", i);
					find = true;
					}
				case 4 -> {
					fc.transferCase(a, t, i);
					find = true;
				}
				case 5 -> {
					System.out.println("back to menu");
					isRunning = false;
				}
					}
				}
			}if(!find) {
				System.out.println("Sorry, I don't have your information.");
			}
		}
		
			}
		}
	

