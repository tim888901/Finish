package newBankingSystem;

public class AccountInformation {
	private int age;
	private int accountId;
	private String name;
	private double balance;
	public AccountInformation() {};
	public AccountInformation(int age, int accountId, String name, double balance) {
		this.age = age;
		this.accountId = accountId;
		this.name = name;
		this.balance = balance;
	}
	public int getAge() {return this.age;}
	public int getAccountId() {return this.accountId;}
	public String getName() {return this.name;}
	public double getBalance() {return this.balance;}
	public void setBalance(double balance) {this.balance = balance;}
	
	
}
