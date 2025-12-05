package newBankingSystem;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Writer {
	public static void toJson(Pack p) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("newBanking.json");
		
		try {
			om.writeValue(file, p);
			System.out.println("save complete: "+ file.getAbsolutePath());
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	public static void printJson(List<AccountInformation>ai) {
		ObjectMapper om = new ObjectMapper();
		try {
			String ArrayString = om.writeValueAsString(ai);
			System.out.println(ArrayString);
	}catch(JsonProcessingException e) {
		e.printStackTrace();
		}
	}
}