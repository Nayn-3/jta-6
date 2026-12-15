package Joueur;

import Objets.Arme;
import Objets.Gilet;

public class Joueur extends Personnage {
    public int niveau;
    public int experience;
    public Inventaire inventaire; // le meme pour les deux
    public Arme armeEquipee; // null si rien
    public Gilet giletEquipe; // null si rien

    public Joueur(String nom, int vie, int attaque, int gilet, Inventaire inventaire) {
        super(nom, vie, attaque, gilet);
        this.niveau = 1;
        this.experience = 0;
        this.inventaire = inventaire;
        this.armeEquipee = null;
        this.giletEquipe = null;
    }

    public static Joueur brandon(Inventaire inventaire) {
        return new Joueur("Brandon", 100, 25, 5, inventaire);
    }

    public static Joueur maria(Inventaire inventaire) {
        return new Joueur("Maria", 90, 28, 4, inventaire);
    }

    // attaque + bonus de l'arme
    @Override
    public int attaqueTotale() {
        return this.attaque + (armeEquipee == null ? 0 : armeEquipee.attaque);
    }

    // défense + bonus du gilet
    @Override
    public int defenseTotale() {
        return this.gilet + (giletEquipe == null ? 0 : giletEquipe.defense);
    }

    public void afficherEquipement() {
        System.out.println(nom + " | Arme : " + (armeEquipee == null ? "aucune" : armeEquipee.nom)
                + " | Gilet : " + (giletEquipe == null ? "aucun" : giletEquipe.nom)
                + " | ATK " + attaqueTotale() + " | DEF " + defenseTotale());
    }

    // il faut 100 xp pour le niv 2, 200 pour le niv 3 etc......
    public int xpPourNiveauSuivant() {
        return 100 * niveau;
    }

    // while au cas où on gagne plusieurs niveaux d'un coup
    public void gagnerExperience(int xp) {
        if (xp <= 0) {
            return;
        }
        experience += xp;
        System.out.println(nom + " gagne " + xp + " XP (" + experience + "/" + xpPourNiveauSuivant() + ").");
        while (experience >= xpPourNiveauSuivant()) {
            experience -= xpPourNiveauSuivant();
            monterNiveau();
        }
    }

    // level up : stats en plus et on remet la vie au max
    private void monterNiveau() {
        niveau++;
        vieMax += 10;
        attaque += 3;
        gilet += 1;
        vie = vieMax;
        System.out.println(nom + " passe niveau " + niveau + " ! (PV max " + vieMax + ", ATK de base " + attaque + ", DEF de base " + gilet + ")");
    }
}
