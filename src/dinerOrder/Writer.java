package dinerOrder;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Writer {
	public static void WritertoJson(Pack p) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("Diner.json");
		
		try {
			om.writeValue(file, p);
			System.out.println("save complete "+file.getAbsolutePath());
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	public static void printJson(List<Menu>m, String s) {
		ObjectMapper om = new ObjectMapper();
		String ArrayString;
		try {
			List<Menu>sort = m.stream()
				.filter(n -> n.getCategory().equals(s))
				.collect(Collectors.toList());
			ArrayString = om.writeValueAsString(sort);
			System.out.println(ArrayString);
		}catch(JsonProcessingException e){
			e.printStackTrace();
		}
	}
}
