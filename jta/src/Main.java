import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        Joueur brandon = Joueur.brandon();
        Joueur maria = Joueur.maria();
        int niveauRef = Math.max(brandon.niveau, maria.niveau);

        PNJ ennemi1 = switch (random.nextInt(3)) {
            case 0 -> PNJ.membreGangRival(niveauRef);
            case 1 -> PNJ.policier(niveauRef);
            default -> PNJ.animalSauvage(niveauRef);
        };

        Combat combat1 = new Combat(brandon, maria, ennemi1, scanner);
        combat1.demarrer();

        scanner.close();
    }
}