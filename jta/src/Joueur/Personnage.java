package Joueur;


public class Personnage {
	public String nom;
	public int vie;
	public int vieMax; // PV maximum : on ne peut pas se soigner au-delà
	public int attaque;
	public int gilet;
	
	public Personnage(String nom, int vie, int attaque, int gilet) {
		this.nom = nom;
		this.vie = vie;
		this.vieMax = vie;
		this.attaque = attaque;
		this.gilet = gilet;
	}
	
	public boolean estVivant() {
        return this.vie > 0;
    }

    // Attaque totale (Joueur ajoute le bonus de son arme équipée)
    public int attaqueTotale() {
        return this.attaque;
    }

    // Défense totale (Joueur ajoute le bonus de son gilet équipé)
    public int defenseTotale() {
        return this.gilet;
    }

    public int recevoirDegats(int degatsBruts) {
        int degatsReduits = (int) (degatsBruts * (100.0 / (100.0 + defenseTotale())));
        int degatsFinaux = Math.max(1, degatsReduits);

        this.vie -= degatsFinaux;
        if (this.vie < 0) {
            this.vie = 0;
        }
        return degatsFinaux;
    }

    // Soigne sans dépasser vieMax. Retourne les PV réellement récupérés.
    public int seSoigner(int montantSoin) {
        if (montantSoin <= 0) {
            return 0;
        }
        int avant = this.vie;
        this.vie = Math.min(this.vieMax, this.vie + montantSoin);
        return this.vie - avant;
    }
}
