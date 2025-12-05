package bankingSystem;
import java.util.List;

public class History {
	public void mainLogic(List<Record>rc, String info) {
		boolean find = false;
		System.out.println("====your transaction history====");
		for(Record rd : rc) {
			if(rd.getName().contains(info)) {
			System.out.println(rd);
			find = true;
				}
			}if(!find) {
				System.out.println("There is no transaction history");
			}
		}
	}

