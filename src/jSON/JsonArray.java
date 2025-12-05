package jSON;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class JsonArray {
	public static void main(String[]args) {
		JSONArray pets2 = new JSONArray();
		
		JSONObject pet1 = new JSONObject();
		  pet1.put("name", "Max");
	        pet1.put("type", "Dog");
	        pet1.put("age", 3);
	        pet1.put("happy", true);
	    	JSONObject pet2 = new JSONObject();
			  pet2.put("name", "Dolly");
		        pet2.put("type", "Dog");
		        pet2.put("age", 14);
		        pet2.put("happy", false);
	    
		pets2.put(pet1);
		pets2.put(pet2);
		
		try(FileWriter fw = new FileWriter("pets.json")){
			fw.write(pets2.toString(4));
			System.out.println("寫入成功");
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
