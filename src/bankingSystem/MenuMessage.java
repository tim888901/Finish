package bankingSystem;



public class MenuMessage {
	public void MainSystemMessage() {
		System.out.println("Welcome to the account system"
				+ "\n 1.Registration"
				+ "\n 2.Log in"
				+ "\n 3.Query(Administrator only)"
				+ "\n 4.Exit");
	}
	public void Loginmessage() {
		System.out.println("Which function do you want to use?"
				+ "\n 1.Balance inquiry"
				+ "\n 2.Deposit or Withdraw money"
				+ "\n 3.Transaction history"
				+ "\n 4.Exit");
	}
}
