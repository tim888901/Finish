package movieBooking;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;
import java.util.*;

public class Writer {
	public static void toJson(List<Customer>c) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("movieRecord.json");
		try {
			om.writeValue(file, c);
			System.out.println("save complete: "+ file.getAbsolutePath());
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}
}
