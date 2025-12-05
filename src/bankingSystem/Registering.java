package bankingSystem;

public class Registering{
	private String name;
	private String account;
	private String password;
	public Registering(String name, String account, String password) {
		this.name = name;
		this.account = account;
		this.password = password;
	}
	public String getName() {return this.name;}
	public String getAccount() {return this.account;}
	public String getPassword() {return this.password;}
}
