package newBankingSystem;
import java.util.List;

public class Pack {
	private String topName;
	private List<AccountInformation>ai;
	public Pack() {}
	public Pack(String topName, List<AccountInformation>ai) {
		this.topName = topName;
		this.ai = ai;
	}
	public String getTopName() {return this.topName;}
	public List<AccountInformation> getAi(){return this.ai;}
}
