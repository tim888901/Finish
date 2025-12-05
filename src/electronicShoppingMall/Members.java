package electronicShoppingMall;

public class Members {
	private String name;
	private String gender;
	private String account;
	private String password;
	public Members(String name, String gender, String account, String password) {
		this.name = name;
		this.gender = gender;
		this.account = account;
		this.password = password;
	}
	public String getName() {return this.name;}
	public String getGender() {return this.gender;}
	public String getAccount() {return this.account;}
	public String getPassword() {return this.password;}
}
