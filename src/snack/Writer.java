package snack;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;

public class Writer {
	public static void toJson(Pack p) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("Snack.json");
		
		try {
			om.writeValue(file, p);
			System.out.println("成功將資料寫入檔案: " + file.getAbsolutePath());
		}catch(IOException e) {
			e.printStackTrace();
			
		}
	}
}
