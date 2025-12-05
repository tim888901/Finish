package newBankingSystem;

public class Transfer {
	private int accountId;
	private double price;
	public Transfer(int accountId, double price) {
		this.accountId = accountId;
		this.price = price;
	}
	public int getAccountId() {return this.accountId;}
	public double getPrice() {return this.price;}
}
