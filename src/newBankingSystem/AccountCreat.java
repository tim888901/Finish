package newBankingSystem;

public class AccountCreat {
	private int accountId;
	private String accountNumber;
	private String passWord;
	public AccountCreat(int accountId, String accountNumber, String passWord) {
		this.accountId = accountId;
		this.accountNumber = accountNumber;
		this.passWord = passWord;
	}
	public int getAccountId() {return this.accountId;}
	public String getAccountNumber() {return this.accountNumber;}
	public String getPassWord() {return this.passWord;}
}
