package newBankingSystem;

public class InsufficientException extends RuntimeException{
	public InsufficientException() {
		System.out.println("Insufficient balance");
	}
}
