package bookkeeping;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SystemFields {
	private String name;
	private double deposit;
	private double spend;
	private double currentAmount;
	private LocalDate localDate;
	public SystemFields() {}
	public SystemFields(String name, double deposit, double spend, double currentAmount, LocalDate localDate) {
		this.name = name;
		this.deposit = deposit;
		this.spend = spend;
		this.currentAmount = currentAmount;
		this.localDate = localDate;
	}
	public String getName() {return this.name;}
	public double getDeposit() {return this.deposit;}
	public double getSpend() {return this.spend;}
	public double getCurrentAount() {return this.currentAmount;}
	public LocalDate getLocalDate() {return this.localDate;}
	@Override
	public String toString() {
		DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy/MM/dd");
		return "Name: "+name+" Deposite: "+deposit+" Spend: "+spend+" currentAmount: "+currentAmount+
				" Date: "+localDate.format(f);
	}
}
