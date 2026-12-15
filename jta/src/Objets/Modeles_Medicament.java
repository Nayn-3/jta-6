package Objets;

public enum Modeles_Medicament {
    BANDAGE("bandage", 50, Rarete.Commun, 15),
    TROUSSE("trousse de soins", 200, Rarete.Rare, 35),
    ADRENALINE("seringue d'adrenaline", 600, Rarete.Epique, 60),
    KIT_CHIRURGIE("kit de chirurgie", 1500, Rarete.Legendaire, 100);

    private final String nom;
    private final int valeur;
    private final Rarete rarete;
    private final int soin;

    Modeles_Medicament(String nom, int valeur, Rarete rarete, int soin) {
        this.nom = nom;
        this.valeur = valeur;
        this.rarete = rarete;
        this.soin = soin;
    }

    public Medicament creerMedicament() {
        return new Medicament(nom, valeur, rarete, soin);
    }
}
