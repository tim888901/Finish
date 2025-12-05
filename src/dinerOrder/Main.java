package dinerOrder;
import java.util.*;

public class Main {
	public static void main(String[]args) {
		List<Menu>m = new ArrayList<>();
		List<OrderList>o = new ArrayList<>();
		MenuList ml = new MenuList();
		ml.allMeals(m);
		Pack p = new Pack("Top", m);
		Writer.WritertoJson(p);
		MainSystem ms = new MainSystem();
		ms.Ms(m, o);
	}
}
