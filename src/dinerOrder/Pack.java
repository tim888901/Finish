package dinerOrder;
import java.util.*;
public class Pack {
	private String packName;
	private List<Menu>m;
	public Pack() {}
	public Pack(String packName, List<Menu>m) {
		this.packName = packName;
		this.m = m;
	}
	public String getPackName() {return this.packName;}
	public List<Menu> getM(){return this.m;}
}
