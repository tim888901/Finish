package restaurantSales;
import java.util.*;


public class Main {
	public static void main(String[]args) {
		//建立一個新menu LIST
		List<Menu>menu = new ArrayList<>();
		//enter方法將資料寫進menu裡面
		menuList ml = new menuList();
		ml.enter(menu);
		//Pack方法第一欄取餐廳名字，第二欄放上已加入資料的menu LIST
		Pack p = new Pack("new restaurant", menu);
		Writer.trans(p);
	}
}
