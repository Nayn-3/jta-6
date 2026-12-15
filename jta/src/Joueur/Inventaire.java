package Joueur;

import Objets.*;

import java.util.ArrayList;
import java.util.List;

public class Inventaire {
    // inventaire commun à Brandon et Maria
    
    public List<Arme> armes;
    public List<Gilet> gilets;
    public List<Voiture> voitures;
    public List<Medicament> medicaments;
    public List<Objet> objetsCollection; // objets à revendre
    public int argent;

    // un peu d'argent au début
    public Inventaire(int argentDepart) {
        this.armes = new ArrayList<>();
        this.gilets = new ArrayList<>();
        this.voitures = new ArrayList<>();
        this.medicaments = new ArrayList<>();
        this.objetsCollection = new ArrayList<>();
        this.argent = argentDepart;
    }


    public void ajouterArme(Arme arme) {
        armes.add(arme);
    }

    public void ajouterGilet(Gilet g) {
        gilets.add(g);
    }

    public void ajouterVoiture(Voiture voiture) {
        voitures.add(voiture);
    }

    public void ajouterMedicament(Medicament medicament) {
        medicaments.add(medicament);
    }

    public void ajouterObjetCollection(Objet objet) {
        objetsCollection.add(objet);
    }


    public void gagnerArgent(int montant) {
        if (montant > 0) {
            argent += montant;
        }
    }

    // false si pas assez d'argent
    public boolean depenserArgent(int montant) {
        if (montant < 0 || montant > argent) {
            return false;
        }
        argent -= montant;
        return true;
    }


    // enlève le medicament et renvoie combien il soigne
    public int utiliserMedicament(int index) {
        if (index < 0 || index >= medicaments.size()) {
            return 0;
        }
        Medicament m = medicaments.remove(index);
        return m.soin;
    }


    public void afficher() {
        System.out.println("===== INVENTAIRE =====");
        System.out.println("Argent : " + argent + " $");

        System.out.println("Armes :");
        for (int i = 0; i < armes.size(); i++) {
            Arme a = armes.get(i);
            System.out.println("  " + (i + 1) + ". " + a.nom + " [" + a.rarete + "] +" + a.attaque + " ATK");
        }
        System.out.println("Gilets :");
        for (int i = 0; i < gilets.size(); i++) {
            Gilet g = gilets.get(i);
            System.out.println("  " + (i + 1) + ". " + g.nom + " [" + g.rarete + "] +" + g.defense + " DEF");
        }
        System.out.println("Voitures :");
        for (int i = 0; i < voitures.size(); i++) {
            Voiture v = voitures.get(i);
            System.out.println("  " + (i + 1) + ". " + v.nom + " [" + v.rarete + "]");
        }
        System.out.println("Médicaments :");
        for (int i = 0; i < medicaments.size(); i++) {
            Medicament m = medicaments.get(i);
            System.out.println("  " + (i + 1) + ". " + m.nom + " (+" + m.soin + " PV)");
        }
        System.out.println("Objets à collectionner :");
        for (int i = 0; i < objetsCollection.size(); i++) {
            Objet o = objetsCollection.get(i);
            System.out.println("  " + (i + 1) + ". " + o.nom + " [" + o.rarete + "] valeur " + o.valeur + " $");
        }
        System.out.println("======================");
    }
}
