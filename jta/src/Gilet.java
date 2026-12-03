public class Gilet extends Objet {
	int defense;
	public Gilet(String nom, int valeur, int defense, Rarete rarete) {
		super(nom, valeur, rarete);
		this.defense = defense;
	}
}
