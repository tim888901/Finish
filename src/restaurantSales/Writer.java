package restaurantSales;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.*;
import java.util.List;

public class Writer {
	public static void trans(Pack p) {
		//java的Map相似，值與鍵 value & key
		//建立 ObjectMapper，用於將 Java 物件轉換為 JSON。
		ObjectMapper om = new ObjectMapper();
		//交代路徑
		File file = new File("restaurant_nested_data.json");
		try {
			//om放入路徑與pack
			om.writeValue(file, p);
			//告知絕對路徑getAbsolutePath
			System.out.println("成功將 Menu 資料寫入檔案: " + file.getAbsolutePath());
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
