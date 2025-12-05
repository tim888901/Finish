package jSON;

import org.json.JSONObject;
import java.io.*;

public class Test{
	public static void main(String[]args) {
		JSONObject pet = new JSONObject();
		pet.put("name", "Max");
		pet.put("type", "Dog");
		pet.put("age", 3);
		pet.put("happy", true);
		
		try(FileWriter file = new FileWriter("pet.json")){
			file.write(pet.toString(4));//4個空格縮排
			System.out.println("寫入成功");
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}