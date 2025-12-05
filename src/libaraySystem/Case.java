package libaraySystem;

public enum Case {
	SINGUP(1),
	BORROW(2),
	ADMIN(3),
	EXIT(4);
	private int choose;
	Case(int choose){
		this.choose = choose;
	}
	public static Case choice(int value) {
		for(Case c : Case.values()) {
			if(c.choose == value) {
				return c;
			}
		}
		throw new IllegalArgumentException("Invalid choice value: " + value);
	}
}
