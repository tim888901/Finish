package bankingSystem;
import java.util.Scanner;
import java.util.List;

public class RegisterLogic {
	public void mainLogic(Scanner i, List<Registering>r, List<DepositorInfo>d) {
			boolean run2 = true;
			boolean find = false;
			while(run2) {
				System.out.println("Confirm if you are an adult, Please enter your age:");
				int age = i.nextInt();
				if(age < 18) {
					System.out.println("Sorry, minors cannot create an account.");
					run2 = false;
				}if(age >= 18) {
				System.out.println("-----Please input your name or input b to back menu------");
				String name = i.next();
				if(!name.equals("b")) {
				for(Registering re : r) {
					if(re.getName().contains(name)) {
						System.out.println("-----Sorry, this name is already in use."
								+ " Please choose a different name.-----");
						find = true;
						run2 = false;
						}
					}if(!find) {
						System.out.println("------Please input your account------");
						String account = i.next();
						System.out.println("------Please input your password------");
						String password = i.next();
						r.add(new Registering(name, account, password));
						System.out.println("======Registration completed!!======");
						System.out.println("To create a new account, you must first deposit 10."
								+ " Thank you for your cooperation.");
								d.add(new DepositorInfo(name, age, 10));
						run2 = false;
						}
					}if(name.equals("b")) {
						run2 = false;
					}
				}
			}
	}
}