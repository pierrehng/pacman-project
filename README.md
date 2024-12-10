# PACMAN Project - Bienvenue !

## Présentation du jeu

Ce jeu est un reboot de Pacman réalisé dans le cadre d'un projet scolaire.

## Lancement du jeu

Pour ouvrir le jeu, depuis un terminal Windows :

### 1. Trouver le bon fichier 
Se placer dans le dossier pacman-project-new\pacman-project\target (qui contient le fichier .jar) avec la commande cd, 
en fonction de l'emplacement de ce fichier sur votre ordinateur.

Exemple : cd C:\Users\nomUtilisateur\Downloads\pacman-project-new\pacman-project\target

### 2. Exécuter le fichier .jar avec Java
Exécuter la commande :
java -jar pacman-project-0.0.1-SNAPSHOT.jar

## Déplacement

Ce jeu utilise un menu dynamique, ce qui signifie que vous contrôlez Pac-man même dans le menu.

Pour vous déplacer, utilisez les touches ZQSD (resp. Haut, Gauche, Bas, Droite).
Les différentes options disponibles depuis le menu sont déclenchées en ramassant la gommette qui correspond à l'option souhaitée. 

Pour lancer une partie, déplacez-vous sur la gommette jaune à gauche de la case nommée "Nouvelle partie".
Pour quitter le jeu, rendez-vous sur la gommette "Quitter".

## But du jeu

Vous gagnez la partie si vous ramassez toutes les gommettes sur un niveau. Chaque gommette fera augmenter votre score.
Attention, si vous touchez les fantômes, vous pouvez perdre des vies puis la partie !
Lorsque vous gagnez la partie, vous passez au niveau suivant. Vous gagnerez alors encore plus de points par gommette.

## Captures d'écran détaillées

### 1. Menu

Le premier écran affiché à l'ouverture est le menu principal. Voici comment il fonctionne :

![Description du menu principal](readme_files/guide_menu.png)

### 2. Partie en cours

Voici maintenant tous les éléments à connaître sur le jeu en lui-même :

![Description d'une partie](readme_files/guide_game.png)

## Crédits

Auteurs :
Adrien JACQUOT
Léo PROUHET
Pierre HOANG
Robin TAVARES

Merci aux professeurs de l'ENSEM qui nous ont fourni le squelette du moteur de jeu.
