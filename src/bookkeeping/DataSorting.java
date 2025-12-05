package bookkeeping;
import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class DataSorting {
	public Map<String, List<SystemFields>>mainLogic(List<SystemFields>s){
		Map<String, List<SystemFields>>group = s.stream()
				.collect(Collectors.groupingBy(SystemFields::getName));
				group.forEach((name, list)->{
					System.out.println("=====Name: "+name+"=====");
					list.forEach(n->{
						System.out.println(n);
					});
				});
				return group;
	}
}
