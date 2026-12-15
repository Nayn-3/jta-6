package Serveur;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.io.IOException;
import java.net.*;
import java.util.Collections;

import java.util.Random;
import java.util.Scanner;

public class Serveur {

    public void interfaceMult(Scanner scanner) {
        boolean dansServeur = true;
        while (dansServeur) {
            System.out.println("\n===== Combat Multijoueur =====");
            System.out.println("1. Héberger un combat");
            System.out.println("2. Rejoindre un combat");
            System.out.println("0. Sortir");

            switch (lireChoix(scanner)) {
                case 1 -> hebergerServeur();
                case 2 ->
                    rejoindreServeur(scanner);
                case 0 -> dansServeur = false;
                default -> System.out.println("Choix invalide.");
            }
        }
    }
    private int lireChoix(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return -1;
        }
        int choix = scanner.nextInt();
        scanner.nextLine();
        return choix;
    }
    public void hebergerServeur() {
        try {
            ServerSocket serveur = new ServerSocket(0);
            int port = serveur.getLocalPort();
            System.out.println("Port : " + port);
            System.out.println("En attente d'un adversaire...");
            Socket adversaire = serveur.accept(); // bloque jusqu'à ce que quelqu'un se connecte
            System.out.println("Un adversaire est connecté");

        } catch (IOException e) {
            System.out.println("Impossible d'ouvrir le serveur : " + e.getMessage());
        }
    }

    public void rejoindreServeur(Scanner scanner) {
        System.out.println("Entrer le port du serveur :");
        int port = lireChoix(scanner);
        try {
            Socket socket = new Socket("localhost", port);
            System.out.println("Connecté à l'hôte");
            socket.close();
        } catch (IOException e) {
            System.out.println("Impossible de se connecter : " + e.getMessage());
        }
    }

}
