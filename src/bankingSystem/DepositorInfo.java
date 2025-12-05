package bankingSystem;

public class DepositorInfo {
	private String name;
	private int age;
	private double price;
		public DepositorInfo() {}
		public DepositorInfo(String name, int age, double price) {
			this.name = name;
			this.age = age;
			this.price = price;
	}
		public String getName() {return this.name;}
		public int getAge() {return this.age;}
		public double getPrice() {return this.price;}
		public void setPrice(double price) {this.price = price;}
		
		@Override
		public String toString() {
			return "name "+ name + " age "+ age + " price "+price;
		}
}
