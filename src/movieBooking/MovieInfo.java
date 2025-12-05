package movieBooking;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MovieInfo {
	private String name;
	private String grading;
	private LocalDateTime dateTime;
	public MovieInfo(String name, String grading, LocalDateTime dateTime) {
		this.name = name;
		this.grading = grading;
		this.dateTime = dateTime;
	}
	public String getName() {return this.name;}
	public String getGrading() {return this.grading;}
	public LocalDateTime getDateTime() {return this.dateTime;}
	
	@Override
	public String toString() {
		DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
		return "name: "+name+" grading: "+grading+" Showtimes: "+dateTime.format(f);
	}
}
