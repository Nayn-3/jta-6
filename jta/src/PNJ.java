import Joueur.*;
import java.util.Random;

public class PNJ extends Personnage {
    public int experience;  // XP donnée au joueur quand le PNJ est vaincu
    public int argent;      // argent donné au joueur quand le PNJ est vaincu
    public int precision;   // chance de toucher sa cible, en % (le sujet : "s'il arrive à vous toucher")

    private static final Random random = new Random();

    public PNJ(String nom, int vie, int attaque, int gilet, int experience, int argent, int precision) {
        super(nom, vie, attaque, gilet);
        this.experience = experience;
        this.argent = argent;
        this.precision = precision;
    }

    // Tire au sort si l'attaque du PNJ touche
    public boolean toucheSaCible() {
        return random.nextInt(100) < precision;
    }

    // Les stats de l'ennemi augmentent de 15 % par niveau du joueur
    private static double multiplicateurNiveau(int niveauJoueur) {
        int niveauValide = Math.max(1, niveauJoueur);
        return 1.0 + (niveauValide - 1) * 0.15;
    }

    // Crée un PNJ à partir de ses stats de base, adaptées au niveau du joueur
    // (la précision, elle, ne change pas avec le niveau)
    private static PNJ creer(String nom, int vie, int attaque, int gilet, int experience, int argent,
                             int precision, int niveauJoueur) {
        double mult = multiplicateurNiveau(niveauJoueur);
        return new PNJ(
                nom,
                (int) Math.round(vie * mult),
                (int) Math.round(attaque * mult),
                (int) Math.round(gilet * mult),
                (int) Math.round(experience * mult),
                (int) Math.round(argent * mult),
                precision
        );
    }

    public static PNJ membreGangRival(int niveauJoueur) {
        return creer("Viper", 85, 18, 4, 50, 120, 75, niveauJoueur);
    }

    public static PNJ policier(int niveauJoueur) {
        return creer("Agent de Slice City", 100, 20, 8, 70, 150, 85, niveauJoueur);
    }

    public static PNJ animalSauvage(int niveauJoueur) {
        return creer("Rottweiler enragé", 65, 22, 0, 40, 50, 70, niveauJoueur);
    }

    public static PNJ adversaireAleatoire(int niveauJoueur) {
        return switch (random.nextInt(3)) {
            case 0 -> membreGangRival(niveauJoueur);
            case 1 -> policier(niveauJoueur);
            default -> animalSauvage(niveauJoueur);
        };
    }
}
