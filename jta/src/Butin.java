import Joueur.*;
import Objets.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// gère les objets qu'on gagne aléatoirement
public class Butin {
    private static final int CHANCE_BUTIN = 30; // en %
    private static final Random random = new Random();

    // null si l'ennemi lache rien
    public static Objet tirer() {
        if (random.nextInt(100) >= CHANCE_BUTIN) {
            return null;
        }
        return tirerObjet();
    }

    // on a forcément un objet (pour les caches)
    public static Objet tirerObjet() {

        // d'abord le type d'objet
        List<Objet> possibles = new ArrayList<>();
        switch (random.nextInt(5)) {
            case 0 -> { for (Modeles_Arme m : Modeles_Arme.values()) possibles.add(m.Creer_arme()); }
            case 1 -> { for (Modeles_Gilet m : Modeles_Gilet.values()) possibles.add(m.Creer_gilet()); }
            case 2 -> { for (Modeles_Voiture m : Modeles_Voiture.values()) possibles.add(m.creerVoiture()); }
            case 3 -> { for (Modeles_Medicament m : Modeles_Medicament.values()) possibles.add(m.creerMedicament()); }
            default -> { for (Modeles_Collection m : Modeles_Collection.values()) possibles.add(m.creerObjet()); }
        }

        // puis l'objet selon la rareté
        return tirageSelonRarete(possibles);
    }

    // les communs tombent plus souvent que les légendaires
    public static Objet tirageSelonRarete(List<Objet> objets) {
        int total = 0;
        for (Objet o : objets) {
            total += o.rarete.poids;
        }
        int tirage = random.nextInt(total);
        for (Objet o : objets) {
            tirage -= o.rarete.poids;
            if (tirage < 0) {
                return o;
            }
        }
        return objets.get(0); 
    }

    // met l'objet dans la bonne liste
    public static void ajouterAInventaire(Objet objet, Inventaire inventaire) {
        if (objet instanceof Arme a) {
            inventaire.ajouterArme(a);
        } else if (objet instanceof Gilet g) {
            inventaire.ajouterGilet(g);
        } else if (objet instanceof Voiture v) {
            inventaire.ajouterVoiture(v);
        } else if (objet instanceof Medicament m) {
            inventaire.ajouterMedicament(m);
        } else {
            inventaire.ajouterObjetCollection(objet);
        }
    }
}
