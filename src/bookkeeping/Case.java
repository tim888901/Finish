package bookkeeping;

public enum Case {
	ACCOUNTING(1),
	HISTORY(2),
	EXIT(3);
	private int choose;
	Case(int choose) {
		this.choose = choose;
	}
	public int getChoose() {return this.choose;}
	public static Case choice(int value) {
		for(Case c : Case.values()) {
			if(c.choose == value) {
				return c;
			}
		}
		throw new IllegalArgumentException("Invalid choice value: " + value);
	}
}
