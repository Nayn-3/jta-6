// Les lieux de Slice City. Chaque lieu a son type d'ennemi.
public enum Lieu {
    PORT("le port de Slice City", TypeEnnemi.GANG),
    QUARTIER_EST("les ruelles du quartier Est", TypeEnnemi.GANG),
    CENTRE_VILLE("le centre-ville", TypeEnnemi.POLICE),
    COMMISSARIAT("les abords du commissariat", TypeEnnemi.POLICE),
    FORET("la forêt de Pinecrest", TypeEnnemi.ANIMAL),
    CASSE("la casse automobile", TypeEnnemi.ANIMAL);

    public enum TypeEnnemi { GANG, POLICE, ANIMAL }

    public final String nom;
    public final TypeEnnemi typeEnnemi;

    Lieu(String nom, TypeEnnemi typeEnnemi) {
        this.nom = nom;
        this.typeEnnemi = typeEnnemi;
    }

    // Crée l'ennemi qu'on peut croiser dans ce lieu
    public PNJ creerEnnemi(int niveauJoueur) {
        return switch (typeEnnemi) {
            case GANG -> PNJ.membreGangRival(niveauJoueur);
            case POLICE -> PNJ.policier(niveauJoueur);
            case ANIMAL -> PNJ.animalSauvage(niveauJoueur);
        };
    }
}
