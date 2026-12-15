# JTA 6 : Slice City

Noms:
Yann Melchers
Mathis Roquillon

Jeu en console : Brandon et Maria dans la ville de Slice City.

## Prérequis

- Java 17 ou plus récent (`java -version` pour vérifier)

## Lancer le jeu

Depuis la racine du projet :

```bash
./play.sh
```

Sans le script (par exemple sous Windows) :

```bash
javac -encoding UTF-8 -d jta/out $(find jta/src -name '*.java')
java -Dstdout.encoding=UTF-8 -cp jta/out Main
```

On joue en tapant le numéro du choix voulu, puis Entrée.

## Multijoueur (combat PvP)

Les deux joueurs jouent sur le même ordinateur, chacun dans son terminal.

1. Ouvrir deux terminaux et lancer `./play.sh` dans chacun.
2. **Joueur 1** : choisir `6. Combat Multijoueur`, puis `1. Héberger un combat`.
   Le jeu affiche un numéro de port (par exemple `Port : 54321`).
3. **Joueur 2** : choisir `6. Combat Multijoueur`, puis `2. Rejoindre un combat`,
   et taper le port affiché chez le joueur 1.
4. Le combat commence : chaque joueur attaque l'autre à tour de rôle.

## Organisation du code

- `jta/src/` : menu principal (`Main`), ville, combats, boutique, équipement, ennemis
- `jta/src/Joueur/` : personnages et inventaire
- `jta/src/Objets/` : armes, gilets, médicaments, voitures, objets à collectionner
- `jta/src/Serveur/` : mode multijoueur

##Utilisation de l'IA:

- Rédaction du README
- debugging
- Refactor du code
- Commentaires dans le code  
