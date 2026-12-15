package Objets;

// Objets à collectionner : ils ne servent à rien en combat mais se revendent en boutique
public enum Modeles_Collection {
    CHAINE("chaine en argent", 150, Rarete.Commun),
    MONTRE("montre en or", 600, Rarete.Rare),
    TABLEAU("tableau vole", 2500, Rarete.Epique),
    DIAMANT("diamant rose", 10000, Rarete.Legendaire);

    private final String nom;
    private final int valeur;
    private final Rarete rarete;

    Modeles_Collection(String nom, int valeur, Rarete rarete) {
        this.nom = nom;
        this.valeur = valeur;
        this.rarete = rarete;
    }

    public Objet creerObjet() {
        return new Objet(nom, valeur, rarete);
    }
}
