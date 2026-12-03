
public class Personnage {
	String nom;
	int vie;
	int attaque;
	int gilet;
	
	public Personnage(String nom, int vie, int attaque, int gilet) {
		this.nom = nom;
		this.vie = vie;
		this.attaque = attaque;
		this.gilet = gilet;
	}
	
	public boolean estVivant() {
        return this.vie > 0;
    }

    public int recevoirDegats(int degatsBruts) {
        int degatsReduits = (int) (degatsBruts * (100.0 / (100.0 + this.gilet)));
        int degatsFinaux = Math.max(1, degatsReduits);

        this.vie -= degatsFinaux;
        if (this.vie < 0) {
            this.vie = 0;
        }
        return degatsFinaux;
    }

    public void seSoigner(int montantSoin) {
        if (montantSoin > 0) {
            this.vie += montantSoin;
        }
    }
}
