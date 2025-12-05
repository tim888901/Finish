package breedingDogs;

public class Message {
	public void mainSystemMessage() {
		System.out.println("welcome to Pet Information System,"
				+ "\n We'll help you learn more about raising a dog,"
				+ "\n 1.View"
				+ "\n 2.Query"
				+ "\n 3.Exit");
	}
	public void queryMessage() {
		System.out.println(""
				+ "\n 1.All Large size dogs"
				+ "\n 2.All medium size dogs"
				+ "\n 3.All small size dogs"
				+ "\n 4.Recommended dog breeds for entry"
				+ "\n 5.Exit");
	}
	public void newbieMessage() {
		System.out.println("Very good, our reason for recommending the following dog breeds,"
				+ "\n is that they are very well-behaved and docile, suitable for beginners"
				+ "\n ===============");
	}
}
