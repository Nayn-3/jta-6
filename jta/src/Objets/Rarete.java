package Objets;

public enum Rarete {
    // tirage du butin aléatoire (plus c'est grand plus souvent ça tombe)
    Commun(60), Rare(25), Epique(12), Legendaire(3);

    public final int poids;

    Rarete(int poids) {
        this.poids = poids;
    }
}
