package breedingDogs;
import java.util.List;

public class ViewLogic {
	public void mainLogic(List<Doginfo>di) {
		System.out.println("-----A list of many popular dog breeds-----");
		Write.printall(di);
	}
}
