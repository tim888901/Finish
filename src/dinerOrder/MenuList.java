package dinerOrder;
import java.util.*;

public class MenuList {
	public void allMeals(List<Menu>m) {
		m.add(new Menu("sirloinSteak", 200, "beef"));
		m.add(new Menu("filetMignon", 350, "beef"));
		m.add(new Menu("DartaBeef", 400, "beef"));
		m.add(new Menu("HalibutFillet", 300, "seafood"));
		m.add(new Menu("GrilledScallops", 100, "seafood"));
		m.add(new Menu("grilledLobster", 1100, "seafood"));
		m.add(new Menu("porkRibs", 200, "pork"));
		m.add(new Menu("GrilledPorkChops", 150, "pork"));
		m.add(new Menu("rackOfLambs", 200, "mutton"));
		m.add(new Menu("RoastLegOfLamb", 250, "mutton"));
		m.add(new Menu("Chef'sSoup", 50, "seafood"));
	}
}
