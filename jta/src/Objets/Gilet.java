package Objets;

public class Gilet extends Objet {
	public int defense;
	public Gilet(String nom, int valeur, Rarete rarete, int defense) {
		super(nom, valeur, rarete);
		this.defense = defense;
	}
}
