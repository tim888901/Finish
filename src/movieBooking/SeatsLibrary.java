package movieBooking;
import java.util.List;

public class SeatsLibrary {
	public void AlreadyReserved(List<Seats>s) {
		s.add(new Seats("A", 7));//test
		s.add(new Seats("B", 1));//test
		s.add(new Seats("C", 2));//test
		s.add(new Seats("A", 1));//test
		s.add(new Seats("B", 2));//test
	}
}
