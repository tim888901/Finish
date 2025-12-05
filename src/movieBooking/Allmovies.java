package movieBooking;
import java.util.List;
import java.time.LocalDateTime;

public class Allmovies {
	public void movies(List<MovieInfo>mi) {
		LocalDateTime movieTime = LocalDateTime.of(2025,12,25,14,30);
		mi.add(new MovieInfo("RealSteel", "G", movieTime));
		mi.add(new MovieInfo("SnowWhite", "G", movieTime.plusHours(3).plusMinutes(20)));
		mi.add(new MovieInfo("Frozen", "G", movieTime.plusDays(1).plusHours(1)));
		mi.add(new MovieInfo("NeedForSpeed", "PG", movieTime.plusDays(1).plusMinutes(30)));
		mi.add(new MovieInfo("TexasChainsawMessacre", "NC17", movieTime.plusHours(4)));
		mi.add(new MovieInfo("SpiderMan", "PG", movieTime.plusDays(1).plusHours(2)));
	}
}
