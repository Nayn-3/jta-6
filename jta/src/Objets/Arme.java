package Objets;

public class Arme extends Objet {
	public int attaque;
	
	public Arme(String nom, int valeur, Rarete rarete, int attaque) {
		super(nom, valeur,  rarete);
		this.attaque = attaque;
	}
}
