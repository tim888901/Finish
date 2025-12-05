package bankingSystem;

public class Record {
	private String name;
	private String state;
	private double price;
		public Record(String name, String state, double price) {
		this.name = name;
		this.state = state;
		this.price = price;
	}
		public String getName() {return this.name;}
		public String getState() {return this.state;}
		public double getPrice() {return this.price;}
		
		@Override
		public String toString() {
			return "name: "+ name + " state: "+ state+" price: "+price;
		}
}
