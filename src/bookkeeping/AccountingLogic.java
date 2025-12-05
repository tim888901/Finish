package bookkeeping;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class AccountingLogic {
	public void mainLogic(Scanner i, List<SystemFields>s, LocalDate date) {
		int Regret = -1;
		boolean isRunning = true;
		while(isRunning) {
		System.out.println("Please enter your name");
		String name = i.next();
		
		System.out.println("Please enter how much was deposited today.(input -1 back menu)");
			double deposit = readDouble(i);
			if(deposit == Regret) return;
			System.out.println("Please enter how much was spend today.(input -1 back menu)");
			double spend = readDouble(i);
			if(spend == Regret) return;
			double total = deposit - spend;
		
		s.add(new SystemFields(name, deposit, spend, total, date));
		Write.toJson(s);
		isRunning = false;
			}
		}
	private double readDouble(Scanner i) {
		while(true) {
			try {
				return i.nextDouble();
				}catch(InputMismatchException e) {
					System.out.println("Please input correct price, not char:");
					i.next();
				}
			}
		}
	}

