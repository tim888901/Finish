package electronicShoppingMall;

public enum Case {
	BROWSING(1),
	PURCHASE(2),
	SETTLE(3),
	EXIT(4);
	private int choose;
	Case(int choose){this.choose = choose;}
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
