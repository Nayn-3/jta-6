package Objets;

public enum Modeles_Arme {
    Pistolet("pistolet", 500, Rarete.Commun, 5),
    Mitraillette("mitraillette", 1000, Rarete.Rare, 10),
    AK47("AK47", 5000, Rarete.Epique, 15),
    RPG("RPG", 15000, Rarete.Legendaire, 30);

    private String nom;
    private int valeur;
    private Rarete rarete;
    private int attaque;

    Modeles_Arme(String nom, int valeur, Rarete rarete, int attaque){
        this.nom = nom;
        this.valeur = valeur;
        this.rarete = rarete;
        this.attaque = attaque;
    }
    public Arme Creer_arme(){
        return new Arme(nom, valeur, rarete, attaque);
    }
}
