import java.util.Scanner;

public class Combat {
    Personnage brandon;
    Personnage maria;
    Personnage actif;
    Personnage ennemi;
    Scanner scanner;

    public Combat(Personnage brandon, Personnage maria, Personnage ennemi, Scanner scanner) {
        this.brandon = brandon;
        this.maria = maria;
        this.actif = (brandon.vie > 0) ? brandon : maria;
        this.ennemi = ennemi;
        this.scanner = scanner;
    }

    public void demarrer() {
        System.out.println("Début du combat contre " + ennemi.nom + " !");

        while ((brandon.vie > 0 || maria.vie > 0) && ennemi.vie > 0) {
            if (actif.vie <= 0) {
                actif = (actif == brandon) ? maria : brandon;
                System.out.println(actif.nom + " prend le relais !");
            }

            boolean tourTermine = tourJoueur();

            if (!tourTermine) {
                continue; 
            }

            if (ennemi.vie > 0) {
                tourEnnemi();
            }
        }

        if (ennemi.vie <= 0) {
            System.out.println("Victoire ! " + ennemi.nom + " est vaincu.");
        } else {
            System.out.println("Défaite... Brandon et Maria sont tombés.");
        }
    }

    private boolean tourJoueur() {
        Personnage autre = (actif == brandon) ? maria : brandon;

        System.out.println("\nTour de " + actif.nom + " (" + actif.vie + " PV) | Ennemi : " + ennemi.nom + " (" + ennemi.vie + " PV)");
        System.out.println("1. Attaquer");
        System.out.println("2. Se soigner");
        System.out.println("3. Alterner avec " + autre.nom + " (" + autre.vie + " PV)");

        if (!scanner.hasNextInt()) {
            System.out.println("Entrée invalide, vous passez votre tour.");
            scanner.nextLine();
            return true;
        }

        int choix = scanner.nextInt();
        scanner.nextLine();

        switch (choix) {
            case 1 -> {
                attaquer(actif, ennemi);
                return true;
            }
            case 2 -> {
                soigner(actif);
                return true;
            }
            case 3 -> {
                if (autre.vie > 0) {
                    actif = autre;
                    System.out.println("Vous passez sur " + actif.nom + " !");
                    return false;
                } else {
                    System.out.println(autre.nom + " est KO, impossible d'alterner.");
                    return false;
                }
            }
            default -> {
                System.out.println("Choix invalide, vous passez votre tour.");
                return true;
            }
        }
    }

    private void tourEnnemi() {
        System.out.println("\nTour de " + ennemi.nom + " (" + ennemi.vie + " PV) :");
        attaquer(ennemi, actif);
    }

    private void attaquer(Personnage lanceur, Personnage cible) {
        int degats = Math.max(1, lanceur.attaque - cible.gilet);
        cible.vie = Math.max(0, cible.vie - degats);
        System.out.println(lanceur.nom + " attaque " + cible.nom + " et inflige " + degats + " dégâts (PV restants de " + cible.nom + " : " + cible.vie + ").");
    }

    private void soigner(Personnage personnage) {
        int soin = 20;
        personnage.seSoigner(soin);
        System.out.println(personnage.nom + " se soigne de +" + soin + " PV (PV actuels : " + personnage.vie + ").");
    }
}