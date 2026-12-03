
public class Joueur extends Personnage {
	int niveau;
	
	public Joueur(String nom, int vie, int attaque, int gilet, int niveau) {
		super(nom, vie, attaque, gilet);
		this.niveau = niveau;
	}
}
