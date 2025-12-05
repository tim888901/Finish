package bankingSystem;

import java.util.*;

public class Pack {
	private String topName;
	private List<DepositorInfo>di;
	public Pack() {}
	public Pack(String topName, List<DepositorInfo>di) {
		this.topName = topName;
		this.di = di;
	}
	public String getTopName() {return this.topName;}
	public List<DepositorInfo> getDi(){return this.di;}
}
