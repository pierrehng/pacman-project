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
    private int score;
	
	/**
	 * Constructeur avec fichier source pour le help
	 * 
	 */
	public PacmanGame(String source) {
		
		this.labyrinth = new Labyrinth();
        this.pacman = new Pacman(20, 20);
        this.controller = new PacmanController();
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

	/**
	 * verifier si le jeu est fini
	 */
	@Override
	public boolean isFinished() {
		// le jeu n'est jamais fini
		return (this.score >= labyrinth.getGoal());
	}

}
