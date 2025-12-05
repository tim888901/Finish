package jSON;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadTest {
	public static void main(String[]args) {
		 StringBuilder content = new StringBuilder();
		try (BufferedReader br = new BufferedReader(new FileReader("pet.json"))){
			String line;
			while((line = br.readLine())!=null){
				content.append(line);
			}
			 JSONObject pet = new JSONObject(content.toString());
			 System.out.println("名字：" + pet.getString("name"));
	            System.out.println("種類：" + pet.getString("type"));
	            System.out.println("年齡：" + pet.getInt("age"));
	            System.out.println("快樂嗎：" + pet.getBoolean("happy"));
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
