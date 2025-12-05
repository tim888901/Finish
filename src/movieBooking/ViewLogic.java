package movieBooking;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ViewLogic {
	public void mainLogic(List<MovieInfo>mi) {
		Map<String, List<MovieInfo>>group = mi.stream()
				.collect(Collectors.groupingBy(n -> n.getGrading()));
		group.forEach((grading, list)->{
			System.out.println("======"+grading+"======");
			list.stream()
				.forEach(n -> {
					System.out.println(n);
				});
		});
	}
}
