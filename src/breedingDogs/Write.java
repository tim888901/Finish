package breedingDogs;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Write {
	public static void toJson(Pack p) {
		ObjectMapper om = new ObjectMapper();
		File file = new File("breedDog.json");
		
		try {
			om.writeValue(file, p);
			System.out.println("save complete "+file.getAbsolutePath());
		}catch(IOException e){
			e.printStackTrace();
		}
	}
	public static void printall(List<Doginfo>di) {
		ObjectMapper om = new ObjectMapper();
		String ArrayString;
		try {
			Map<Object, List<Doginfo>>sizeGroup = di.stream()
					.collect(Collectors.groupingBy(n -> n.getSized()));
					sizeGroup.forEach((sized, list)->{
						System.out.println("----"+sized+"----");
						list.stream()
						.forEach(n -> System.out.println(n));
					});
			ArrayString = om.writeValueAsString(sizeGroup);
			System.out.println(ArrayString);
		}catch(JsonProcessingException e) {
			e.printStackTrace();
		}
	}
}
