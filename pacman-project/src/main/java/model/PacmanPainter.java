package model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import engine.GamePainter;

/**
 * @author Horatiu Cirstea, Vincent Thomas
 *
 * afficheur graphique pour le game
 * 
 */
public class PacmanPainter implements GamePainter {
	

	/**
	 * la taille des cases
	 */
	protected static final int WIDTH = 20;
	protected static final int HEIGHT = 20;
	
	/**
	 * Creation du labyrinthe
	 */
	
	private Labyrinth labyrinth;

	/**
	 * appelle constructeur parent
	 * 
	 * @param game
	 *            le jeutest a afficher
	 */
	public PacmanPainter(Labyrinth labyrinth) { // Il faudra certainement ajouter le joueur et les monstres ici
        this.labyrinth = labyrinth;
    }
	
	
	/**
	 * methode redefinie de Afficheur retourne une image du jeu
	 */
	@Override
	public void draw(BufferedImage im) {
		
		// Certainement a retirer et remplacer par l'affichage des coordonnees du joueur
		Graphics2D crayon = (Graphics2D) im.getGraphics();
		crayon.setColor(Color.orange);
		crayon.fillOval(360,180,18,18);
		
		for (int l=0; l<labyrinth.getHeight(); l++) {
            for (int c=0; c<labyrinth.getWidth(); c++) {
                if (labyrinth.getCellType(l, c) == 1) { // mur
                    crayon.setColor(Color.black);
                    crayon.fillRect(c * WIDTH, l * HEIGHT, WIDTH, HEIGHT); // Décalage n°c * L, n°l * H, taille de cellule L * H
                }
            }
        }
	}

	@Override
	public int getWidth() {
		return WIDTH;
	}

	@Override
	public int getHeight() {
		return HEIGHT;
	}

}
