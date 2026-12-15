package Joueur;


public class Personnage {
	public String nom;
	public int vie;
	public int vieMax; // on ne peut pas se soigner au dessus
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

    // Dans Jouuer pour l'attaque totale (avec les différentes armes)
    public int attaqueTotale() {
        return this.attaque;
    }

    // dans Joueur pour la defense totale (avec les différents gilets)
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

    // renvoie les pv vraiment récupérés (à cause de vieMax)
    public int seSoigner(int montantSoin) {
        if (montantSoin <= 0) {
            return 0;
        }
        int avant = this.vie;
        this.vie = Math.min(this.vieMax, this.vie + montantSoin);
        return this.vie - avant;
    }
}
