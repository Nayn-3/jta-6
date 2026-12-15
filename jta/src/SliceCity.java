import Joueur.*;
import Objets.Modeles_Voiture;
import Objets.Objet;
import Objets.Voiture;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// Déplacement dans Slice City : on arrive dans un lieu au hasard,
// où l'on trouve une voiture, une cache d'objets ou des ennemis.
public class SliceCity {
    private static final Random random = new Random();

    public void seDeplacer(Joueur brandon, Joueur maria, Joueur actif, Scanner scanner) {
        Inventaire inv = brandon.inventaire;
        Lieu lieu = Lieu.values()[random.nextInt(Lieu.values().length)];

        // Moyen de transport : la meilleure voiture de l'inventaire, sinon à pied
        String transport = "à pied";
        if (!inv.voitures.isEmpty()) {
            Voiture meilleure = inv.voitures.get(0);
            for (Voiture v : inv.voitures) {
                if (v.valeur > meilleure.valeur) meilleure = v;
            }
            transport = "en " + meilleure.nom;
        }
        System.out.println("\nVous partez " + transport + " et arrivez dans " + lieu.nom + "...");

        int tirage = random.nextInt(100);
        if (tirage < 50) {
            // 50 % : des ennemis
            int niveauRef = Math.max(brandon.niveau, maria.niveau);
            PNJ ennemi = lieu.creerEnnemi(niveauRef);
            System.out.println("Attention, " + ennemi.nom + " vous barre la route !");
            boolean victoire = new Combat(brandon, maria, actif, ennemi, scanner).demarrer();
            if (!victoire) {
                allerHopital(brandon, maria, inv);
            }
        } else if (tirage < 75) {
            // 25 % : une voiture abandonnée
            List<Objet> voitures = new ArrayList<>();
            for (Modeles_Voiture m : Modeles_Voiture.values()) voitures.add(m.creerVoiture());
            Voiture voiture = (Voiture) Butin.tirageSelonRarete(voitures); // selon la rareté
            inv.ajouterVoiture(voiture);
            System.out.println("Une " + voiture.nom + " [" + voiture.rarete + "] traîne là avec les clés sur le contact. Vous la prenez !");
        } else {
            // 25 % : une cache avec un objet
            Objet objet = Butin.tirerObjet();
            Butin.ajouterAInventaire(objet, inv);
            System.out.println("Vous trouvez une cache ! Elle contient : " + objet.nom + " [" + objet.rarete + "].");
        }
    }

    // Après une défaite : les deux personnages se réveillent à l'hôpital
    // avec la moitié de leurs PV, et les frais coûtent la moitié de l'argent.
    private void allerHopital(Joueur brandon, Joueur maria, Inventaire inv) {
        brandon.vie = brandon.vieMax / 2;
        maria.vie = maria.vieMax / 2;
        int frais = inv.argent / 2;
        inv.depenserArgent(frais);
        System.out.println("Vous vous réveillez à l'hôpital de Slice City. Frais médicaux : " + frais + " $.");
    }
}
