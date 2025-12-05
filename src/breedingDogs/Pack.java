package breedingDogs;
import java.util.List;

public class Pack {
	private String topName;
	private List<Doginfo>di;
	public Pack() {}
	public Pack(String topName, List<Doginfo>di) {
		this.topName = topName;
		this.di = di;
	}
	public String getTopName(){return this.topName;}
	public List<Doginfo> getDi(){return this.di;}
}
