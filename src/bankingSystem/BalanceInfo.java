package bankingSystem;

public class BalanceInfo {
	public void mainLogic(DepositorInfo de) {
		System.out.println("-----Your account information-----"
				+ "\n Your Name: "+de.getName()
				+ "\n Your Balance: "+de.getPrice()
				+ "\n ---------------------------------");
	}
}
