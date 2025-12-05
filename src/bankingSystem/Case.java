package bankingSystem;

public enum Case {
	REGISTER(1),
	LOGIN(2),
	QUERY(3),
	EXIT(4);
	private int choice;
	Case(int choice) {this.choice = choice;}
	public int getChoice() {return this.choice;}
	public static Case choose(int value) {
		for(Case c : Case.values()) {
			if(c.choice == value) {
				return c;
			}
		}
		throw new IllegalArgumentException("Invalid choice value: " + value);
	}
}
