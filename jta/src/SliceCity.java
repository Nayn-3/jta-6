import Joueur.*;
import Objets.Modeles_Voiture;
import Objets.Objet;
import Objets.Voiture;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// quand on se déplace on tombe sur un lieu au hasard avec soit des ennemis, soit une voiture, soit une cache

public class SliceCity {
    private static final Random random = new Random();

    public void seDeplacer(Joueur brandon, Joueur maria, Joueur actif, Scanner scanner) {
        Inventaire inv = brandon.inventaire;
        Lieu lieu = Lieu.values()[random.nextInt(Lieu.values().length)];

        // on prend la voiture la plus chère, sinon à pied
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
            // 50% ennemi
            int niveauRef = Math.max(brandon.niveau, maria.niveau);
            PNJ ennemi = lieu.creerEnnemi(niveauRef);
            System.out.println("Attention, " + ennemi.nom + " vous barre la route !");
            boolean victoire = new Combat(brandon, maria, actif, ennemi, scanner).demarrer();
            if (!victoire) {
                allerHopital(brandon, maria, inv);
            }
        } else if (tirage < 75) {
            // 25% voiture
            List<Objet> voitures = new ArrayList<>();
            for (Modeles_Voiture m : Modeles_Voiture.values()) voitures.add(m.creerVoiture());
            Voiture voiture = (Voiture) Butin.tirageSelonRarete(voitures);
            inv.ajouterVoiture(voiture);
            System.out.println("Une " + voiture.nom + " [" + voiture.rarete + "] traîne là avec les clés sur le contact. Vous la prenez !");
        } else {
            // 25% cache
            Objet objet = Butin.tirerObjet();
            Butin.ajouterAInventaire(objet, inv);
            System.out.println("Vous trouvez une cache ! Elle contient : " + objet.nom + " [" + objet.rarete + "].");
        }
    }

    // si on perd : retour à l'hopital avec la moitié des pv
    // et on enleve la moitié de notre argent
    private void allerHopital(Joueur brandon, Joueur maria, Inventaire inv) {
        brandon.vie = brandon.vieMax / 2;
        maria.vie = maria.vieMax / 2;
        int frais = inv.argent / 2;
        inv.depenserArgent(frais);
        System.out.println("Vous vous réveillez à l'hôpital de Slice City. Frais médicaux : " + frais + " $.");
    }
}
