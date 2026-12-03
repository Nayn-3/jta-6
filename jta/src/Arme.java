public class Arme extends Objet {
	int attaque;
	
	public Arme(String nom, int valeur, int quantite, int attaque) {
		super(nom, valeur, quantite);
		this.attaque = attaque;
	}
}
