public class Medicament extends Objet {
	int soin;

	public Medicament(String nom, int valeur, Rarete rarete, int soin) {
		super(nom, valeur, rarete);
		this.soin = soin;
	}
}
