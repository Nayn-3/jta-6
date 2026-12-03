public class Medicament extends Objet {
	int soin;
	
	public Medicament(String nom, int quantite, int valeur, int soin) {
		super(nom, valeur, quantite);
		this.soin = soin;
	}
}
