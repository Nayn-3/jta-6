import Joueur.*;
import Serveur.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Un seul inventaire partagé par Brandon et Maria, avec un peu d'argent au départ
        Inventaire inventaire = new Inventaire(500);
        Joueur brandon = Joueur.brandon(inventaire);
        Joueur maria = Joueur.maria(inventaire);
        Joueur actif = brandon; // personnage contrôlé (il commence les combats)

        SliceCity ville = new SliceCity();
        Boutique boutique = new Boutique();
        Serveur serveur = new Serveur();
        MenuEquipement menuEquipement = new MenuEquipement();

        System.out.println("Bienvenue à Slice City, Brandon et Maria !");

        boolean enJeu = true;
        while (enJeu) {
            Joueur autre = (actif == brandon) ? maria : brandon;

            System.out.println("\n===== JTA 6 : SLICE CITY =====");
            System.out.println("Personnage actif : " + actif.nom + " (niv. " + actif.niveau + ", "
                    + actif.vie + "/" + actif.vieMax + " PV) | Argent : " + inventaire.argent + " $");
            System.out.println("1. Se déplacer dans Slice City");
            System.out.println("2. Voir l'inventaire");
            System.out.println("3. S'équiper");
            System.out.println("4. Aller à la boutique (acheter / vendre)");
            System.out.println("5. Passer à " + autre.nom);
            System.out.println("6. Combat Multijoueur");
            System.out.println("0. Quitter");

            int choix = -1;
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
            }
            scanner.nextLine();

            switch (choix) {
                case 1 -> ville.seDeplacer(brandon, maria, actif, scanner);
                case 2 -> {
                    brandon.afficherEquipement();
                    maria.afficherEquipement();
                    inventaire.afficher();
                }
                case 3 -> menuEquipement.ouvrir(brandon, maria, actif, scanner);
                case 4 -> boutique.ouvrir(brandon, maria, scanner);
                case 5 -> {
                    actif = autre;
                    System.out.println("Vous contrôlez maintenant " + actif.nom + ".");
                }
                case 6 -> serveur.interfaceMult(scanner);
                case 0 -> enJeu = false;
                default -> System.out.println("Choix invalide.");
            }
        }

        System.out.println("À bientôt dans Slice City !");
        scanner.close();
    }
}
