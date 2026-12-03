public class PNJ extends Personnage {
    int experience;
    int argent;

    public PNJ(String nom, int vie, int attaque, int gilet, int experience, int argent) {
        super(nom, vie, attaque, gilet);
        this.experience = experience;
        this.argent = argent;
    }

    private static double multiplicateurNiveau(int niveauJoueur) {
        int niveauValide = Math.max(1, niveauJoueur);
        return 1.0 + (niveauValide - 1) * 0.15;
    }

    public static PNJ membreGangRival(int niveauJoueur) {
        double mult = multiplicateurNiveau(niveauJoueur);
        return new PNJ(
                "Viper",
                (int) Math.round(85 * mult),
                (int) Math.round(18 * mult),
                (int) Math.round(4 * mult),
                (int) Math.round(50 * mult),
                (int) Math.round(120 * mult)
        );
    }

    public static PNJ policier(int niveauJoueur) {
        double mult = multiplicateurNiveau(niveauJoueur);
        return new PNJ(
                "Agent de Slice City",
                (int) Math.round(100 * mult),
                (int) Math.round(20 * mult),
                (int) Math.round(8 * mult),
                (int) Math.round(70 * mult),
                (int) Math.round(150 * mult)
        );
    }

    public static PNJ animalSauvage(int niveauJoueur) {
        double mult = multiplicateurNiveau(niveauJoueur);
        return new PNJ(
                "Rottweiler enragé",
                (int) Math.round(65 * mult),
                (int) Math.round(22 * mult),
                0,
                (int) Math.round(40 * mult),
                (int) Math.round(50 * mult)
        );
    }
    
    public static PNJ adversaireAleatoire(int niveauJoueur) {
        int tirage = (int) (Math.random() * 3);
        return switch (tirage) {
            case 0 -> membreGangRival(niveauJoueur);
            case 1 -> policier(niveauJoueur);
            default -> animalSauvage(niveauJoueur);
        };
    }
}