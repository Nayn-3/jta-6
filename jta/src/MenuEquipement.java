import Joueur.*;
import Objets.Arme;
import Objets.Gilet;
import Objets.Objet;

import java.util.Scanner;

// menu pour équiper Brandon et Maria
// chacun a son arme et son gilet mais ils piochent dans le meme inventaire
// donc on peut pas équiper un truc que l'autre a déjà
public class MenuEquipement {

    public void ouvrir(Joueur brandon, Joueur maria, Scanner scanner) {
        ouvrir(brandon, maria, brandon, scanner);
    }

    public void ouvrir(Joueur brandon, Joueur maria, Joueur selectionne, Scanner scanner) {
        boolean dansMenu = true;

        while (dansMenu) {
            Joueur autre = (selectionne == brandon) ? maria : brandon;

            System.out.println("\n===== ÉQUIPEMENT =====");
            brandon.afficherEquipement();
            maria.afficherEquipement();
            System.out.println("Personnage sélectionné : " + selectionne.nom);
            System.out.println("1. Équiper une arme");
            System.out.println("2. Équiper un gilet pare-balles");
            System.out.println("3. Retirer l'arme");
            System.out.println("4. Retirer le gilet");
            System.out.println("5. Passer à " + autre.nom);
            System.out.println("6. Voir l'inventaire");
            System.out.println("0. Retour");

            switch (lireChoix(scanner)) {
                case 1 -> equiperArme(selectionne, autre, scanner);
                case 2 -> equiperGilet(selectionne, autre, scanner);
                case 3 -> {
                    selectionne.armeEquipee = null;
                    System.out.println(selectionne.nom + " range son arme.");
                }
                case 4 -> {
                    selectionne.giletEquipe = null;
                    System.out.println(selectionne.nom + " retire son gilet.");
                }
                case 5 -> {
                    selectionne = autre;
                    System.out.println("Vous passez sur " + selectionne.nom + ".");
                }
                case 6 -> selectionne.inventaire.afficher();
                case 0 -> dansMenu = false;
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private void equiperArme(Joueur joueur, Joueur autre, Scanner scanner) {
        Inventaire inv = joueur.inventaire;
        if (inv.armes.isEmpty()) {
            System.out.println("Aucune arme dans l'inventaire.");
            return;
        }
        for (int i = 0; i < inv.armes.size(); i++) {
            Arme a = inv.armes.get(i);
            System.out.println((i + 1) + ". " + a.nom + " [" + a.rarete + "] +" + a.attaque + " ATK" + quiPorte(a, joueur, autre));
        }
        int index = choisirIndex(inv.armes.size(), scanner);
        if (index < 0) return;

        Arme choisie = inv.armes.get(index);
        if (choisie == autre.armeEquipee) {
            System.out.println(autre.nom + " utilise déjà cette arme.");
            return;
        }
        joueur.armeEquipee = choisie;
        System.out.println(joueur.nom + " équipe " + choisie.nom + ".");
    }

    private void equiperGilet(Joueur joueur, Joueur autre, Scanner scanner) {
        Inventaire inv = joueur.inventaire;
        if (inv.gilets.isEmpty()) {
            System.out.println("Aucun gilet dans l'inventaire.");
            return;
        }
        for (int i = 0; i < inv.gilets.size(); i++) {
            Gilet g = inv.gilets.get(i);
            System.out.println((i + 1) + ". " + g.nom + " [" + g.rarete + "] +" + g.defense + " DEF" + quiPorte(g, joueur, autre));
        }
        int index = choisirIndex(inv.gilets.size(), scanner);
        if (index < 0) return;

        Gilet choisi = inv.gilets.get(index);
        if (choisi == autre.giletEquipe) {
            System.out.println(autre.nom + " porte déjà ce gilet.");
            return;
        }
        joueur.giletEquipe = choisi;
        System.out.println(joueur.nom + " équipe le gilet " + choisi.nom + ".");
    }

    // pour afficher qui porte l'objet
    private String quiPorte(Objet objet, Joueur joueur, Joueur autre) {
        if (objet == joueur.armeEquipee || objet == joueur.giletEquipe) {
            return " (équipé par " + joueur.nom + ")";
        }
        if (objet == autre.armeEquipee || objet == autre.giletEquipe) {
            return " (équipé par " + autre.nom + ")";
        }
        return "";
    }

    // renvoie l'index dans la liste, ou -1 si on fait retour
    private int choisirIndex(int taille, Scanner scanner) {
        System.out.println("0. Retour");
        int choix = lireChoix(scanner);
        if (choix < 1 || choix > taille) {
            return -1;
        }
        return choix - 1;
    }

    // -1 si le joueur ne tape pas un nombre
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
