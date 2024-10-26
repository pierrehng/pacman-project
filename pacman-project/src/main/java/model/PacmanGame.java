package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import engine.Cmd;
import engine.Game;

/**
 *
 * Version avec personnage qui peut se deplacer. A completer dans les versions
 * suivantes.
 * 
 */
public class PacmanGame implements Game {
	
	private Pacman pacman;
    private Labyrinth labyrinth;
    private PacmanController controller;
    private PacmanPainter painter;
    private int score;
    private int scoreManche;
	
	/**
	 * Constructeur avec fichier source pour le help
	 * 
	 */
	public PacmanGame(String source) {
		
		this.labyrinth = new Labyrinth(this, "Menu");
        this.pacman = new Pacman(20, 20);
        this.controller = new PacmanController();
        this.painter = new PacmanPainter(this, this.labyrinth, this.pacman);
        this.score = score;
		
		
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
	 * Fait evoluer le jeu suite a une commande
	 * 
	 * @param commande
	 */
	@Override
	public void evolve(Cmd commande) {
		System.out.println("Execute " + commande);
		System.out.println("Execute "+commande);
		pacman.move(this, commande, labyrinth);
	}
	
	public void startMap() {
		// Nouvelle carte pour la nouvelle partie
		// Remplacer par this.labyrinth = new Labyrinth(this, "Debug");  pour salle de debug
		this.labyrinth = new Labyrinth(this);
		
		painter.setLabyrinth(this.labyrinth);
		
		// Pacman revient en (1,1)
		pacman.setX(20);
		pacman.setY(20);
	}
	
	public void startMenu() {
		// Nouvelle carte pour la nouvelle partie
		this.labyrinth = new Labyrinth(this, "Menu");
		painter.setLabyrinth(this.labyrinth);
		
		// Pacman revient en (1,1)
		pacman.setX(20);
		pacman.setY(20);
	}
	
	public void win() {
		painter.drawWinScreen();
		this.startMenu();
	}
	
	public Pacman getPacman() {
        return pacman; 
    }
	
	public Labyrinth getLabyrinth() {
        return labyrinth; 
    }
	
	public int getScore() {
		return score;
	}
	
	public void setScore(int newScore) {
		score = newScore;
	}
	
	public void addScore(int scoreBonus) {
		score += scoreBonus;
	}
	
	public PacmanPainter getPainter() {
		return this.painter;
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

}
