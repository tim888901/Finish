package snack;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.*;

public class Reader {
	public static Pack readPack(String fileName) {
		ObjectMapper om = new ObjectMapper();
		File file = new File(fileName);
		try {
			Pack p = om.readValue(file, Pack.class);
			return p;
		}catch(IOException e) {
			e.printStackTrace();
			return null;
		}
	}
	public static List<BrandInfo> readList(String fileName){
		ObjectMapper om = new ObjectMapper();
		File file = new File(fileName);
		try {
			return om.readValue(file, 
					TypeFactory.defaultInstance().constructCollectionType(List.class, BrandInfo.class));
		}catch(IOException e) {
			e.printStackTrace();
			return null;
		}
		
	}
}
