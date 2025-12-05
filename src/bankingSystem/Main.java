package bankingSystem;
import java.util.*;

public class Main {
	public static void main(String[]args) {
		List<DepositorInfo>d = new ArrayList<>();
		List<Registering>r = new ArrayList<>();
		List<Record>rc = new ArrayList<>();
		DepositorList dp = new DepositorList();
		dp.Library(d);
		Pack p = new Pack("Top", d);
		Writer.toJson(p);
		MainSystem.mainSystem(r, d, rc);
	}
}
