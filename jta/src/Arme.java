public class Arme extends Objet {
	int attaque;
	
	public Arme(String nom, int valeur, int attaque, Rarete rarete) {
		super(nom, valeur,  rarete);
		this.attaque = attaque;
	}
}
