package bookkeeping;
import java.time.LocalDate;
import java.util.List;

public class Library {
	public static List<SystemFields> datalist(List<SystemFields>s, LocalDate date){
		s.add(new SystemFields("Bob", 100, 50, 50, date));//test
		s.add(new SystemFields("Marry", 50, 40, 10, date));//test
		s.add(new SystemFields("Bob", 200, 150, 50, date));//test
		return s;
	}
}
