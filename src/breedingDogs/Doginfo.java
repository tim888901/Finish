package breedingDogs;

public class Doginfo {
	private String breeds;
	private String sized;
	private int lifeExpectancy;
	private String character;
	public Doginfo() {}
	public Doginfo(String breeds, String sized, int lifeExpectancy, String character) {
		this.breeds = breeds;
		this.sized = sized;
		this.lifeExpectancy = lifeExpectancy;
		this.character = character;
	}
	public String getBreeds() {return this.breeds;}
	public String getSized() {return this.sized;}
	public int getLifeExpectancy() {return this.lifeExpectancy;}
	public String getCharacter() {return this.character;}
	
	@Override
	public String toString() {
		return "breeds: "+breeds+" sized: "+sized+" lifeExpectancy: "+lifeExpectancy+""
				+ " character: "+character;
	}
}
