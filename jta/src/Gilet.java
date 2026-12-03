public class Gilet extends Objet {
	int defense;
	public Gilet(String nom, int valeur, int quantite, int defense) {
		super(nom, valeur, quantite);
		this.defense = defense;
	}
}
