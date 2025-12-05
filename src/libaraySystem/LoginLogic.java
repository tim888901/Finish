package libaraySystem;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class LoginLogic {
	public void mainLogic(List<PassWord>p, List<BooksInfo>books, List<Borrower>b, Scanner i) {
		BorrowLogic borrow = new BorrowLogic();
		boolean isRunning = true;
		while(isRunning) {
			Message.loginTop();
			String select = i.next();
			if(select.equals("b"))return;
			else if(select.equals("y")){
				Message.loginMid();
				String input = i.next();
				Optional<PassWord>find = p.stream()
						.filter(n -> n.getPassword().equals(input))
						.findFirst();
						find.ifPresentOrElse((password)->{
							System.out.println("Login success, welcome "+password.getName());
							borrow.mainLogic(books, b, i, password.getName());
						}, ()->{
							System.out.println("Sorry, Please input again");
						});
			}else{
				Message.loginBottom();
			}
		}
	}
}
