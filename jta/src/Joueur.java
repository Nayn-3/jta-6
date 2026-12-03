public class Joueur extends Personnage {
    int niveau;

    public Joueur(String nom, int vie, int attaque, int gilet) {
        super(nom, vie, attaque, gilet);
        this.niveau = 1;
    }

    public static Joueur brandon() {
        return new Joueur("Brandon", 100, 25, 5);
    }

    public static Joueur maria() {
        return new Joueur("Maria", 90, 28, 4);
    }

    public void gagnerNiveau(int gain) {
        if (gain > 0) {
            this.niveau += gain;
            System.out.println(this.nom + " passe niveau " + this.niveau + " !");
        }
    }
}