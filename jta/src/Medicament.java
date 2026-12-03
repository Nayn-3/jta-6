public class Medicament extends Objet {
	int soin;
	
	public Medicament(String nom, int prix, int soin) {
		super(nom, prix);
		this.soin = soin;
	}
}
