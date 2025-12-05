package restaurantSales;
import java.util.*;

public class Pack {
	private String restaurantName;
	private List<Menu> menuItems;
	public Pack() {
    }
	//設定成可放一個字串參數與一個list並且必須是menu類型的參數
	public Pack(String restaurantName, List<Menu> menuItems) {
		this.restaurantName = restaurantName;
        this.menuItems = menuItems;
	}
	public String getRestaurantName() {return restaurantName;}

    public List<Menu> getMenuItems() {return menuItems;}
}
