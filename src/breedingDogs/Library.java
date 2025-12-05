package breedingDogs;
import java.util.List;

public class Library {
	public void dogsList(List<Doginfo>di) {
		di.add(new Doginfo("Corgi", "Medium", 13, "lively"));
		di.add(new Doginfo("ShibaInu", "Medium", 13, "lively"));
		di.add(new Doginfo("Poodle ", "Small", 14, "clever"));
		di.add(new Doginfo("Maltese", "Small", 14, "clever"));
		di.add(new Doginfo("Pomeranian", "Small", 15, "lively"));
		di.add(new Doginfo("SiberianHusky", "Medium", 13, "lively"));
		di.add(new Doginfo("GoldenRetriever", "Large", 12, "clever"));
		di.add(new Doginfo("LabradorRetriever", "Large", 12, "clever"));
		di.add(new Doginfo("Dachshund", "Small", 14, "clever"));
		di.add(new Doginfo("BichonFrise", "Small", 14, "clever"));
	}
}
