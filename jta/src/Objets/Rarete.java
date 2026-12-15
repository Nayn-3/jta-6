package Objets;

public enum Rarete {
    // Le poids sert au tirage du butin : plus il est grand, plus l'objet tombe souvent
    Commun(60), Rare(25), Epique(12), Legendaire(3);

    public final int poids;

    Rarete(int poids) {
        this.poids = poids;
    }
}
