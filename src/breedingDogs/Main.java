package breedingDogs;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[]args) {
		Library lb = new Library();
		List<Doginfo>di = new ArrayList<>();
		lb.dogsList(di);
		Pack p = new Pack("topName", di);
		Write.toJson(p);
		MainSystem.mainLogic(di);
	}
}
