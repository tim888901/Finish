package bankingSystem;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Writer {
	public static void toJson(Pack p) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("amountManagementSystem.json");
		
		try {
			om.writeValue(file, p);
			System.out.println("save complete "+file.getAbsolutePath());
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	public static void printJson(List<DepositorInfo>di) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("amountManagementSystem.json");
		String ArrayString;
		try {
			ArrayString = om.writeValueAsString(di);
			System.out.println(ArrayString);
		}catch(JsonProcessingException e) {
			e.printStackTrace();
		}
	}
}
