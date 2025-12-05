package libaraySystem;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AllbooksView {
	public Map<String, List<BooksInfo>> view(List<BooksInfo>allBooks) {
		Map<String, List<BooksInfo>>group = allBooks.stream()
				.collect(Collectors.groupingBy(BooksInfo::getType));
		group.forEach((type, list)->{
			System.out.println("=====Type: "+type+" =====");
			list.stream()
			.sorted(Comparator.comparingInt(n->n.getId()))
			.forEach(System.out::println);
		});
		return group;
	}
}
