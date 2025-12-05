package bookkeeping;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[]args) {
		List<SystemFields>s = new ArrayList<>();
		LocalDate date = LocalDate.of(2025,11,25);
		Library.datalist(s, date);
		MainSelect.mainLogic(s, date);
	}
}
