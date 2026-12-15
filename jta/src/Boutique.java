import Joueur.*;
import Objets.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Boutique {

    // Menu principal de la boutique : on reste dedans jusqu'à ce que le joueur choisisse de sortir
    public void ouvrir(Joueur brandon, Joueur maria, Scanner scanner) {
        Inventaire inventaire = brandon.inventaire; // inventaire partagé
        boolean dansBoutique = true;
        while (dansBoutique) {
            System.out.println("\n===== BOUTIQUE DE SLICE CITY =====");
            System.out.println("Votre argent : " + inventaire.argent + " $");
            System.out.println("1. Acheter une arme");
            System.out.println("2. Acheter un gilet pare-balles");
            System.out.println("3. Acheter un médicament");
            System.out.println("4. Acheter une voiture");
            System.out.println("5. Vendre un objet");
            System.out.println("0. Sortir");

            switch (lireChoix(scanner)) {
                case 1 -> acheterArme(inventaire, scanner);
                case 2 -> acheterGilet(inventaire, scanner);
                case 3 -> acheterMedicament(inventaire, scanner);
                case 4 -> acheterVoiture(inventaire, scanner);
                case 5 -> vendre(inventaire, brandon, maria, scanner);
                case 0 -> dansBoutique = false;
                default -> System.out.println("Choix invalide.");
            }
        }
        System.out.println("Vous sortez de la boutique.");
    }

    // ----- Achats : le prix d'un objet est sa valeur -----

    private void acheterArme(Inventaire inventaire, Scanner scanner) {
        Modeles_Arme[] modeles = Modeles_Arme.values();
        for (int i = 0; i < modeles.length; i++) {
            Arme a = modeles[i].Creer_arme();
            System.out.println((i + 1) + ". " + a.nom + " [" + a.rarete + "] +" + a.attaque + " ATK : " + a.valeur + " $");
        }
        int index = choisirIndex(modeles.length, scanner);
        if (index < 0) return;

        Arme arme = modeles[index].Creer_arme();
        if (payer(inventaire, arme)) {
            inventaire.ajouterArme(arme);
        }
    }

    private void acheterGilet(Inventaire inventaire, Scanner scanner) {
        Modeles_Gilet[] modeles = Modeles_Gilet.values();
        for (int i = 0; i < modeles.length; i++) {
            Gilet g = modeles[i].Creer_gilet();
            System.out.println((i + 1) + ". " + g.nom + " [" + g.rarete + "] +" + g.defense + " DEF : " + g.valeur + " $");
        }
        int index = choisirIndex(modeles.length, scanner);
        if (index < 0) return;

        Gilet gilet = modeles[index].Creer_gilet();
        if (payer(inventaire, gilet)) {
            inventaire.ajouterGilet(gilet);
        }
    }

    private void acheterMedicament(Inventaire inventaire, Scanner scanner) {
        Modeles_Medicament[] modeles = Modeles_Medicament.values();
        for (int i = 0; i < modeles.length; i++) {
            Medicament m = modeles[i].creerMedicament();
            System.out.println((i + 1) + ". " + m.nom + " [" + m.rarete + "] +" + m.soin + " PV : " + m.valeur + " $");
        }
        int index = choisirIndex(modeles.length, scanner);
        if (index < 0) return;

        Medicament medicament = modeles[index].creerMedicament();
        if (payer(inventaire, medicament)) {
            inventaire.ajouterMedicament(medicament);
        }
    }

    private void acheterVoiture(Inventaire inventaire, Scanner scanner) {
        Modeles_Voiture[] modeles = Modeles_Voiture.values();
        for (int i = 0; i < modeles.length; i++) {
            Voiture v = modeles[i].creerVoiture();
            System.out.println((i + 1) + ". " + v.nom + " [" + v.rarete + "] : " + v.valeur + " $");
        }
        int index = choisirIndex(modeles.length, scanner);
        if (index < 0) return;

        Voiture voiture = modeles[index].creerVoiture();
        if (payer(inventaire, voiture)) {
            inventaire.ajouterVoiture(voiture);
        }
    }

    // ----- Vente -----
    // Les objets à collectionner se revendent à leur valeur,
    // le reste (armes, gilets, voitures, médicaments) à moitié prix.

    private void vendre(Inventaire inventaire, Joueur brandon, Joueur maria, Scanner scanner) {
        List<Objet> tous = new ArrayList<>();
        tous.addAll(inventaire.objetsCollection);
        tous.addAll(inventaire.armes);
        tous.addAll(inventaire.gilets);
        tous.addAll(inventaire.voitures);
        tous.addAll(inventaire.medicaments);

        if (tous.isEmpty()) {
            System.out.println("Vous n'avez rien à vendre.");
            return;
        }
        for (int i = 0; i < tous.size(); i++) {
            Objet o = tous.get(i);
            System.out.println((i + 1) + ". " + o.nom + " [" + o.rarete + "] : " + prixRevente(o, inventaire) + " $");
        }
        int index = choisirIndex(tous.size(), scanner);
        if (index < 0) return;

        Objet vendu = tous.get(index);
        int prix = prixRevente(vendu, inventaire);

        // Si l'objet vendu était équipé, on le retire au personnage qui le portait
        for (Joueur j : new Joueur[] { brandon, maria }) {
            if (j.armeEquipee == vendu) j.armeEquipee = null;
            if (j.giletEquipe == vendu) j.giletEquipe = null;
        }

        // On le retire de la liste où il se trouve
        inventaire.objetsCollection.remove(vendu);
        inventaire.armes.remove(vendu);
        inventaire.gilets.remove(vendu);
        inventaire.voitures.remove(vendu);
        inventaire.medicaments.remove(vendu);

        inventaire.gagnerArgent(prix);
        System.out.println("Vous vendez " + vendu.nom + " pour " + prix + " $.");
    }

    private int prixRevente(Objet objet, Inventaire inventaire) {
        if (inventaire.objetsCollection.contains(objet)) {
            return objet.valeur;
        }
        return objet.valeur / 2;
    }

    // ----- Outils -----

    // Débite le prix de l'objet. Retourne true si l'achat a réussi.
    private boolean payer(Inventaire inventaire, Objet objet) {
        if (inventaire.depenserArgent(objet.valeur)) {
            System.out.println("Vous achetez " + objet.nom + " pour " + objet.valeur + " $.");
            return true;
        }
        System.out.println("Pas assez d'argent pour " + objet.nom + " (" + objet.valeur + " $).");
        return false;
    }

    // Demande un numéro entre 1 et taille. Retourne l'index (0..taille-1) ou -1 pour annuler.
    private int choisirIndex(int taille, Scanner scanner) {
        System.out.println("0. Retour");
        int choix = lireChoix(scanner);
        if (choix < 1 || choix > taille) {
            return -1;
        }
        return choix - 1;
    }

    // Lit un entier au clavier (-1 si l'entrée n'est pas un nombre)
    private int lireChoix(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return -1;
        }
        int choix = scanner.nextInt();
        scanner.nextLine();
        return choix;
    }
}
