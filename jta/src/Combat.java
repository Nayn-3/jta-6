import Joueur.*;
import Objets.Medicament;
import Objets.Objet;

import java.util.Scanner;

public class Combat {
    Joueur brandon;
    Joueur maria;
    Joueur actif;
    PNJ ennemi;
    Scanner scanner;

    public Combat(Joueur brandon, Joueur maria, PNJ ennemi, Scanner scanner) {
        this(brandon, maria, brandon, ennemi, scanner);
    }

    // premier = le personnage qui commence le combat (s'il n'est pas KO)
    public Combat(Joueur brandon, Joueur maria, Joueur premier, PNJ ennemi, Scanner scanner) {
        this.brandon = brandon;
        this.maria = maria;
        Joueur autre = (premier == brandon) ? maria : brandon;
        this.actif = (premier.vie > 0) ? premier : autre;
        this.ennemi = ennemi;
        this.scanner = scanner;
    }

    // Lance le combat. Retourne true en cas de victoire.
    public boolean demarrer() {
        System.out.println("Début du combat contre " + ennemi.nom + " !");

        while ((brandon.vie > 0 || maria.vie > 0) && ennemi.vie > 0) {
            if (actif.vie <= 0) {
                actif = (actif == brandon) ? maria : brandon;
                System.out.println(actif.nom + " prend le relais !");
            }

            boolean tourTermine = tourJoueur();

            if (!tourTermine) {
                continue; // action annulée ou invalide : le joueur rejoue
            }

            if (ennemi.vie > 0) {
                tourEnnemi();
            }
        }

        if (ennemi.vie <= 0) {
            System.out.println("Victoire ! " + ennemi.nom + " est vaincu.");
            distribuerRecompenses();
            return true;
        } else {
            System.out.println("Défaite... Brandon et Maria sont tombés.");
            return false;
        }
    }

    // Après une victoire : XP pour les deux personnages, argent et butin dans l'inventaire partagé
    private void distribuerRecompenses() {
        PNJ pnj = ennemi;
        System.out.println("\n--- Récompenses ---");

        // L'XP est donnée aux personnages encore debout
        for (Joueur j : new Joueur[] { brandon, maria }) {
            if (j.vie > 0) {
                j.gagnerExperience(pnj.experience);
            }
        }

        Inventaire inv = brandon.inventaire;
        inv.gagnerArgent(pnj.argent);
        System.out.println("Vous ramassez " + pnj.argent + " $ (total : " + inv.argent + " $).");

        Objet objet = Butin.tirer();
        if (objet == null) {
            System.out.println(pnj.nom + " n'avait rien d'autre sur lui.");
        } else {
            Butin.ajouterAInventaire(objet, inv);
            System.out.println("Butin : " + objet.nom + " [" + objet.rarete + "] ajouté à l'inventaire !");
        }
    }

    private boolean tourJoueur() {
        Joueur autre = (actif == brandon) ? maria : brandon;

        System.out.println("\nTour de " + actif.nom + " (" + actif.vie + "/" + actif.vieMax + " PV) | Ennemi : " + ennemi.nom + " (" + ennemi.vie + " PV)");
        System.out.println("1. Attaquer");
        System.out.println("2. Se soigner (" + actif.inventaire.medicaments.size() + " médicament(s))");
        System.out.println("3. Alterner avec " + autre.nom + " (" + autre.vie + " PV)");

        if (!scanner.hasNextInt()) {
            System.out.println("Entrée invalide, tapez 1, 2 ou 3.");
            scanner.nextLine();
            return false;
        }

        int choix = scanner.nextInt();
        scanner.nextLine();

        switch (choix) {
            case 1 -> {
                attaquer(actif, ennemi);
                return true;
            }
            case 2 -> {
                // Si aucun médicament n'est utilisé, le tour n'est pas consommé
                return soigner(actif);
            }
            case 3 -> {
                if (autre.vie > 0) {
                    // Alterner compte comme une action : l'ennemi attaque ensuite
                    actif = autre;
                    System.out.println("Vous passez sur " + actif.nom + " !");
                    return true;
                } else {
                    System.out.println(autre.nom + " est KO, impossible d'alterner.");
                    return false;
                }
            }
            default -> {
                System.out.println("Choix invalide, tapez 1, 2 ou 3.");
                return false;
            }
        }
    }

    private void tourEnnemi() {
        System.out.println("\nTour de " + ennemi.nom + " (" + ennemi.vie + " PV) :");
        if (ennemi.toucheSaCible()) {
            attaquer(ennemi, actif);
        } else {
            System.out.println(ennemi.nom + " attaque " + actif.nom + " mais le rate !");
        }
    }

    private void attaquer(Personnage lanceur, Personnage cible) {
        // Dégâts = attaque totale (arme comprise), réduits par la défense totale (gilet compris)
        int degats = cible.recevoirDegats(lanceur.attaqueTotale());
        System.out.println(lanceur.nom + " attaque " + cible.nom + " et inflige " + degats + " dégâts (PV restants de " + cible.nom + " : " + cible.vie + ").");
    }

    // Utilise un médicament de l'inventaire partagé. Retourne true si le tour est joué.
    private boolean soigner(Joueur personnage) {
        Inventaire inv = personnage.inventaire;
        if (inv.medicaments.isEmpty()) {
            System.out.println("Vous n'avez aucun médicament !");
            return false;
        }
        if (personnage.vie >= personnage.vieMax) {
            System.out.println(personnage.nom + " a déjà tous ses PV, inutile de gaspiller un médicament.");
            return false;
        }

        System.out.println("Quel médicament utiliser ?");
        for (int i = 0; i < inv.medicaments.size(); i++) {
            Medicament m = inv.medicaments.get(i);
            System.out.println((i + 1) + ". " + m.nom + " (+" + m.soin + " PV)");
        }
        System.out.println("0. Annuler");

        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Entrée invalide.");
            return false;
        }
        int choix = scanner.nextInt();
        scanner.nextLine();

        int soin = inv.utiliserMedicament(choix - 1);
        if (soin == 0) {
            System.out.println("Aucun médicament utilisé.");
            return false;
        }
        int recupere = personnage.seSoigner(soin);
        System.out.println(personnage.nom + " se soigne de +" + recupere + " PV (PV actuels : " + personnage.vie + "/" + personnage.vieMax + ").");
        return true;
    }
}