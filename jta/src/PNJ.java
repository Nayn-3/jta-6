
public class PNJ extends Personnage {
	int experience;
	int argent;
	
	public PNJ(String nom, int vie, int attaque, int gilet, int experience, int argent) {
		super(nom, vie, attaque, gilet);
		this.experience = experience;
		this.argent = argent;
	}
}
