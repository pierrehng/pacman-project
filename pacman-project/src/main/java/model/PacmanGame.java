package model;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import engine.Cmd;
import engine.Game;
import static model.PacmanPainter.HEIGHT; // Importation statique de HEIGHT = 20
import static model.PacmanPainter.WIDTH; // Importation statique de WIDTH = 20

/**
 *
 */
public class PacmanGame implements Game {

	private Pacman pacman;
	private Labyrinth labyrinth;
	private Ghost[] ghosts;

	private PacmanController controller;
	private PacmanPainter painter;
	private int score;
	private int final_score;
	private int valGomme;
	private int time;
	private int pauseTime;
	private Boolean inLevel;
	private int iframes = 0;
	private int flytime = 0;
	private int lives;
	private int trap;

	/**
	 * Constructeur avec fichier source pour le help et le nombre de ghost
	 */
	public PacmanGame(String source, int ghostCount) {

		this.labyrinth = new Labyrinth(this, "Menu");

		this.pacman = new Pacman(WIDTH, HEIGHT); // position initiale (20,20)
		this.ghosts = new Ghost[ghostCount]; // création des fantomes
		for (int i = 0; i < ghostCount; i++) {
			this.ghosts[i] = new Ghost(0, 0, false, 0);
		}
//		this.ghosts[0] = new Ghost(0, 0, false, 0);
//		this.ghosts[1] = new Ghost(0, 0, false, 0);
//		this.ghosts[2] = new Ghost(0, 0, false, 0);
//		this.ghosts[3] = new Ghost(0, 0, false, 0);

		this.controller = new PacmanController(this);
		this.painter = new PacmanPainter(this, this.labyrinth, this.pacman, this.ghosts);

		this.time = 0;
		this.pauseTime = 0;
		this.score = 0;
		this.final_score = 0;
		this.valGomme = 30;
		this.inLevel = false;
		this.lives = 2;
		this.iframes = 0;
		this.trap = 0;

		BufferedReader helpReader;
		try {
			helpReader = new BufferedReader(new FileReader(source));
			String ligne;
			while ((ligne = helpReader.readLine()) != null) {
				System.out.println(ligne);
			}
			helpReader.close();
		} catch (IOException e) {
			System.out.println("Help not available");
		}
	}

	/**
	 * Constructeur par defaut avec 4 fantomes
	 */
	public PacmanGame(String source) {
		this(source, 4);
	}

	/**
	 * Fait evoluer le jeu suite a une commande
	 * 
	 * @param commande
	 */
	@Override
	public void evolve(Cmd commande) {

		if (pauseTime > 0) {
			pauseTime -= 1;
		} else {
			if (iframes > 0) {
				iframes -= 1;
			}

			if (flytime > 0) {
				flytime -= 1;
			}

			System.out.println("Execute " + commande);
			System.out.println("Execute " + commande);
			pacman.move(this, commande, labyrinth); // Deplacement de Pacman
			pacman.recupBonus(this, labyrinth);
			for (int i = 0; i < ghosts.length; i++) { // Deplacement des fantomes
				ghosts[i].move(this, commande, labyrinth);
				ghosts[i].verifCollision(this, pacman);
				ghosts[i].verifTrap(this, labyrinth);
			}

			if (this.getTrap() > 0 && commande == Cmd.E) {
				pacman.poserTrap(this, labyrinth);
			}

			// Si modifications ici, penser a modifier choixCommandeGhost dans ghost.java,
			// ligne "// Les fantomes doivent sortir du spawner //////////"
			if (this.time < 30 && this.inLevel == true) { // Spawner verrouille initialement
				int[] coordonnees_gene = this.labyrinth.getSpawnerCell();
				this.labyrinth.setCellType(coordonnees_gene[1] - 2, coordonnees_gene[0], 8);
			} else if (this.time == 30 && this.inLevel == true) { // Spawner ouvert
				int[] coordonnees_gene = this.labyrinth.getSpawnerCell();
				this.labyrinth.setCellType(coordonnees_gene[1] - 2, coordonnees_gene[0], 7); // Franchissable par
																								// fantomes seulement
			} else if (this.time == 70 && this.inLevel == true) { // Spawn verrouille pour le reste de la partie
				int[] coordonnees_gene = this.labyrinth.getSpawnerCell();
				this.labyrinth.setCellType(coordonnees_gene[1] - 2, coordonnees_gene[0], 8);
			}
		}
		if (this.lives <= 0) {
			this.endGame();
		}
		this.time += 1; // Une frame s'est ecoulee
	}

	public void startMap() {
		// Nouvelle carte pour la nouvelle partie
		// Remplacer par this.labyrinth = new Labyrinth(this, "Debug"); pour salle de
		// debug
		this.labyrinth = new Labyrinth(this);
		this.inLevel = true;
		this.time = 0;

		painter.setLabyrinth(this.labyrinth);

		// Pacman revient en (1,1)
		pacman.setX(WIDTH); // pacman.setX(20);
		pacman.setY(HEIGHT); // pacman.setY(20);

		// Apparition des fantomes a cote du generateur
		int[] coordonnees_gene = this.labyrinth.getSpawnerCell();
		for (int i = 0; i < ghosts.length; i++) {
			if (i % 4 == 0) {
				ghosts[i] = new Ghost(WIDTH * (coordonnees_gene[0] - 1), HEIGHT * (coordonnees_gene[1]), true, 16 + i % 4);
			}
			if (i % 4 == 1) {
				ghosts[i] = new Ghost(WIDTH * (coordonnees_gene[0] - 1), HEIGHT * (coordonnees_gene[1] - 1), true, 9 + i % 4);
			}
			if (i % 4 == 2) {
				ghosts[i] = new Ghost(WIDTH * (coordonnees_gene[0] + 1), HEIGHT * (coordonnees_gene[1]), true, 7 + i % 4);
			}
			if (i % 4 == 3) {
				ghosts[i] = new Ghost(WIDTH * (coordonnees_gene[0] + 1), HEIGHT * (coordonnees_gene[1] - 1), true, 3 + i % 4);
			}
		}
//		ghosts[0] = new Ghost(20 * (coordonnees_gene[0] + 1), 20 * (coordonnees_gene[1]), true, 16);
//		ghosts[1] = new Ghost(20 * (coordonnees_gene[0] + 1), 20 * (coordonnees_gene[1] - 1), true, 9);
//		ghosts[2] = new Ghost(20 * (coordonnees_gene[0] + 1), 20 * (coordonnees_gene[1]), true, 7);
//		ghosts[3] = new Ghost(20 * (coordonnees_gene[0] + 1), 20 * (coordonnees_gene[1] - 1), true, 3);

		// Premiere partie plus simple
		if (this.score <= 1000) {
			for (int i = 0; i < ghosts.length; i++) {
				ghosts[i].setExtraSlowness(1);
			}
		}

		// Mode difficile :D
		if (this.score >= 50000) {
			for (int i = 0; i < ghosts.length; i++) {
				ghosts[i].setExtraSlowness(-1);
			}
		}
	}

	public void startMenu() {
		// Carte du menu
		this.labyrinth = new Labyrinth(this, "Menu");
		this.inLevel = false;
		this.time = 0;

		painter.setLabyrinth(this.labyrinth);
		for (int i = 0; i < ghosts.length; i++) { // On desactive les fantomes
			ghosts[i].setShow(false);
		}

		// Pacman revient en (1,1)
		pacman.setX(20);
		pacman.setY(20);
	}

	// Victoire - score requis atteint
	public void win() {
		for (int i = 0; i < ghosts.length; i++) { // On cache les fantomes
			ghosts[i].setShow(false);
		}

		this.pauseTime = 25; // Temps d'affichage de l'ecran de victoire = pause

		this.lives += 1;
		this.valGomme += 15; // Bonus de série de victoires
		painter.drawWinScreen(); // On affiche l'ecran de victoire
		this.startMap(); // Et on lance un nouveau niveau (remplacer par this.startMenu si on décide de
							// faire un retour au menu)
	}

	// Getters pour recuperer divers elements de jeu
	public Pacman getPacman() {
		return pacman;
	}

	public Labyrinth getLabyrinth() {
		return labyrinth;
	}

	public PacmanPainter getPainter() {
		return this.painter;
	}

	public int getghostCount() {
		return this.ghosts.length;
	}

	// Score actuel
	public int getScore() {
		return this.score;
	}

	public void setScore(int newScore) {
		this.score = newScore;
	}

	public void addScore(int scoreBonus) {
		this.score += scoreBonus;
	}

	public int getFinalScore() {
		return this.final_score;
	}

	// Temps ecoule actuel
	public int getTime() {
		return this.time;
	}

	// Gain de score apres ramassage gomme, augmente apres chaque niveau termine
	public int getValGomme() {
		return this.valGomme;
	}

	// Nombre de contacts fantomes autorises avant fin de partie
	public int getLives() {
		return this.lives;
	}

	public void loseLife() {
		this.lives -= 1;
	}

	// Frames d'invincibilite = contact avec les fantomes sans incidence tant que
	// iframes >0
	public int getIframes() {
		return this.iframes;
	}

	public void setIframes(int newIFrames) {
		this.iframes = newIFrames;
	}

	// Compteur de pouvoirs piege disponibles
	public void gainTrap() {
		this.trap += 1;
	}

	public void useTrap() {
		this.trap -= 1;
	}

	public int getTrap() {
		return this.trap;
	}

	// Compteur de duree de pouvoir echelle = vol au dessus des murs
	public int getFlyTime() {
		return this.flytime;
	}

	public void addFlyTime(int extraflytime) {
		this.flytime += extraflytime;
	}

	/**
	 * verifier si le jeu est fini
	 */
	@Override
	public boolean isFinished() {
		// le jeu n'est jamais fini
		return false;

		// ### Pour arret si objectif atteint :
		// return (this.score >= labyrinth.getGoal());
	}

	public void endGame() {
		for (int i = 0; i < ghosts.length; i++) { // On cache les fantomes
			ghosts[i].setShow(false);
		}
		this.pauseTime = 25; // Temps d'affichage de l'ecran de defaite = pause
		this.lives = 2;
		this.final_score = this.score;
		this.score = 0;
		this.valGomme = 30; // Bonus de série de victoires
		painter.drawLoseScreen(); // On affiche l'ecran de victoire
		this.startMenu(); // Et on lance un nouveau niveau (remplacer par this.startMenu si on décide de
							// faire un retour au menu)
		this.trap = 0;
	}

	public void returnMenu() {
		for (int i = 0; i < ghosts.length; i++) { // On cache les fantomes
			ghosts[i].setShow(false);
		}
		this.score = 0;
		this.lives = 2;
		this.trap = 0;
		this.startMenu();
	}
}
