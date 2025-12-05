package bookkeeping;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.*;
import java.util.List;

public class Write {
	public static void toJson(List<SystemFields>s) {
		ObjectMapper om = new ObjectMapper();
		om.registerModule(new JavaTimeModule());
		File file = new File("bookkeeping.json");
		try {
			om.writeValue(file, s);
			System.out.println("save complete: "+ file.getAbsolutePath());
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
