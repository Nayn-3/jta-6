public enum Modeles_Voiture {
    PEUGEOT("206", 1000, Rarete.Commun),
    AUDI("RS3", 10000, Rarete.Rare),
    PORSHE("GT3 RS", 30000, Rarete.Epique),
    BUGATTI("CHIRON", 100000, Rarete.Legendaire);

    private String nom;
    private int valeur;
    private Rarete rarete;

    Modeles_Voiture(String nom, int valeur, Rarete rarete){
        this.nom = nom;
        this.valeur = valeur;
        this.rarete = rarete;
    }
    public Voiture Creer_voiture(){
        return new Voiture(nom, valeur, rarete);
    }


}
