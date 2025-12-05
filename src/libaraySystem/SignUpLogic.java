package libaraySystem;
import java.util.List;
import java.util.Scanner;

public class SignUpLogic {
	public void mainLogic(Scanner i, List<PassWord>p) {
		boolean isRunning = true;
		while(isRunning) {
			System.out.println("Please input your name:(or input b back)");
			String name = i.next();
			if(name.equals("b"))return;
			System.out.println("Please create a password that you will not forget:(or input b back)");
			String password = i.next();
			if(password.equals("b"))return;
			p.add(new PassWord(name, password));
			System.out.println("Create success");
			isRunning = false;
		}
	}
}
