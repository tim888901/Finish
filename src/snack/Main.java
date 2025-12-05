package snack;
import java.util.*;

public class Main {
	public static void main(String[]args) {
		String read = "Snack.json";
		Pack pc = Reader.readPack(read);
		List<BrandInfo>bi = new ArrayList<>();
		BrandList bt = new BrandList();
		bt.allBrand(bi);
		Pack p = new Pack("Snacks", bi);
		Writer.toJson(p);
		if (pc != null) {
            System.out.println("頂部名稱 = " + pc.getPackName());
            System.out.println("陣列數量 = " + pc.getBitem().size());
        }
	}
}
