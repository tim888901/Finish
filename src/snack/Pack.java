package snack;
import java.util.*;

public class Pack {
	private String packName;
	private List<BrandInfo>bitem;
	
	public Pack() {}
	public Pack(String packName, List<BrandInfo>bitem) {
		this.packName = packName;
		this.bitem = bitem;
	}
	public String getPackName() {return this.packName;}
	public List<BrandInfo> getBitem(){return this.bitem;}
}
