package breedingDogs;
import java.util.List;
import java.util.stream.Collectors;

public class ClassificationLogic {
	public void mainLogic(List<Doginfo>di, String s) {
		List<Doginfo>sort = di.stream()
				.filter(n -> {
					if(s.equals("clever")) {
						return n.getCharacter().equals(s);
					}else if(!s.equals("clever")) {
						return n.getSized().equals(s);
					}
					return false;
				})
				.collect(Collectors.toList());
		System.out.println(sort);
	}
}
