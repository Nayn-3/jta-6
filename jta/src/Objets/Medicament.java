package Objets;

public class Medicament extends Objet {
	public int soin;

	public Medicament(String nom, int valeur, Rarete rarete, int soin) {
		super(nom, valeur, rarete);
		this.soin = soin;
	}
}
