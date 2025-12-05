package movieBooking;
import java.util.List;
import java.util.ArrayList;

public class Main {
	public static void main(String[]args) {
		List<MovieInfo>mi = new ArrayList<>();
		List<Customer>c = new ArrayList<>();
		List<Seats>s = new ArrayList<>();
		SeatsLibrary st = new SeatsLibrary();
		 Allmovies a = new  Allmovies();
		 a.movies(mi);
		 st.AlreadyReserved(s);
		 MainSystem.mainLogic(mi, c, s);
		 Writer.toJson(c);
	}
}
