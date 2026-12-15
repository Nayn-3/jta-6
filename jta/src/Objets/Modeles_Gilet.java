package Objets;

public enum Modeles_Gilet {
    LEGER("leger", 100, Rarete.Commun, 10),
    MOYEN("moyen", 300, Rarete.Rare, 25),
    LOURD("lourd", 1000, Rarete.Epique, 50);

    private String nom;
    private int valeur;
    private Rarete rarete;
    private int defense;

    Modeles_Gilet(String nom, int valeur, Rarete rarete, int defense){
        this.nom = nom;
        this.valeur = valeur;
        this.rarete = rarete;
        this.defense = defense;
    }
    public Gilet Creer_gilet(){
        return new Gilet(nom, valeur, rarete, defense);
    }
}
