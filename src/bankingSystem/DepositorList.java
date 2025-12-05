package bankingSystem;
import java.util.List;

public class DepositorList {
	public void Library(List<DepositorInfo>depo) {
		depo.add(new DepositorInfo("Test", 10, 2000));
		depo.add(new DepositorInfo("Test2", 20, 2000));
	}
}
