package dinerOrder;

public enum Case {
	VIEW(1),
	ORDER(2),
	EXIT(3);
	private int choice;
	Case(int choice){this.choice = choice;}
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