package Joueur;

import Objets.Arme;
import Objets.Gilet;

public class Joueur extends Personnage {
    public int niveau;
    public int experience; // XP accumulée vers le prochain niveau
    public Inventaire inventaire; // inventaire partagé entre Brandon et Maria
    public Arme armeEquipee;      // arme équipée par CE personnage (null = aucune)
    public Gilet giletEquipe;     // gilet équipé par CE personnage (null = aucun)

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

    // Attaque de base + attaque de l'arme équipée
    @Override
    public int attaqueTotale() {
        return this.attaque + (armeEquipee == null ? 0 : armeEquipee.attaque);
    }

    // Défense de base + défense du gilet équipé
    @Override
    public int defenseTotale() {
        return this.gilet + (giletEquipe == null ? 0 : giletEquipe.defense);
    }

    // Affiche le résumé de l'équipement du personnage
    public void afficherEquipement() {
        System.out.println(nom + " | Arme : " + (armeEquipee == null ? "aucune" : armeEquipee.nom)
                + " | Gilet : " + (giletEquipe == null ? "aucun" : giletEquipe.nom)
                + " | ATK " + attaqueTotale() + " | DEF " + defenseTotale());
    }

    // XP nécessaire pour passer au niveau suivant
    public int xpPourNiveauSuivant() {
        return 100 * niveau;
    }

    // Ajoute de l'XP et fait monter de niveau autant de fois que nécessaire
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

    // Passage de niveau : les statistiques de base augmentent et les PV sont restaurés
    private void monterNiveau() {
        niveau++;
        vieMax += 10;
        attaque += 3;
        gilet += 1;
        vie = vieMax;
        System.out.println(nom + " passe niveau " + niveau + " ! (PV max " + vieMax + ", ATK de base " + attaque + ", DEF de base " + gilet + ")");
    }
}
