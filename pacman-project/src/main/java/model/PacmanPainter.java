package model;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import engine.GamePainter;

/**
 * @author Horatiu Cirstea, Vincent Thomas
 *
 *         afficheur graphique pour le game
 * 
 */
public class PacmanPainter implements GamePainter {

	/**
	 * la taille des cases
	 */
	protected static final int WIDTH = 20;
	protected static final int HEIGHT = 20;

	/**
	 * Creation des entités
	 */

	private Labyrinth labyrinth;
	private Pacman pacman;
	private PacmanGame game;
	private Ghost[] ghosts;
	private int winScreenTime; // Temps restant d'affichage de l'ecran de victoire
	private int loseScreenTime;

	/**
	 * appelle constructeur parent
	 * 
	 * @param game le jeutest a afficher
	 */
	public PacmanPainter(PacmanGame game, Labyrinth labyrinth, Pacman pacman, Ghost[] ghosts) {
		this.labyrinth = labyrinth;
		this.pacman = pacman;
		this.ghosts = ghosts;
		this.game = game;
		this.winScreenTime = 0;
		this.loseScreenTime = 0;
	}

	/**
	 * methode redefinie de Afficheur retourne une image du jeu
	 */
	@Override
	public void draw(BufferedImage im) {

		Graphics2D crayon = (Graphics2D) im.getGraphics();
		
		// Couleurs personnalisees
		Color darkb1 = new Color(0, 23, 50);
		Color darkb2 = new Color(0, 23, 80);
		Color blue2 = new Color(30, 150, 180);
		Color blue3 = new Color(40, 200, 240);
		Color brown = new Color(220, 140, 0);

		for (int l = 0; l < this.labyrinth.getHeight(); l++) {
			for (int c = 0; c < this.labyrinth.getWidth(); c++) {

				if (this.labyrinth.getCellType(l, c) == -2) { // Trap deployee
					crayon.setColor(brown);
					crayon.fillOval(c * WIDTH + 3, l * HEIGHT + 3, 14, 14);
					crayon.setColor(Color.black);
					if (game.getTime() % 20 < 5) {
						crayon.setColor(Color.red);
					}
					crayon.fillOval(c * WIDTH + 6, l * HEIGHT + 6, 8, 8);
				}
				if (Math.abs(this.labyrinth.getCellType(l, c)) == 1) { // Gommes
					crayon.setColor(Color.orange);
					crayon.fillOval(c * WIDTH + 5, l * HEIGHT + 5, 10, 10);
					crayon.setColor(Color.yellow);
					if (game.getTime() % 30 > 26) {
						crayon.setColor(Color.white);
					}
					crayon.fillOval(c * WIDTH + 7, l * HEIGHT + 7, 6, 6);
				}
				if (this.labyrinth.getCellType(l, c) == 2) { // Trap ramassable
					crayon.setColor(Color.blue);
					crayon.fillOval(c * WIDTH + 3, l * HEIGHT + 3, 14, 14);
					crayon.setColor(Color.black);
					if (game.getTime() % 20 < 5) {
						crayon.setColor(Color.cyan);
					}
					crayon.fillOval(c * WIDTH + 7, l * HEIGHT + 7, 6, 6);
				}
				if (this.labyrinth.getCellType(l, c) == 3) { // Echelle
					crayon.setColor(brown);
					crayon.fillRect(c * WIDTH + 3, l * HEIGHT + 3, 3, 14);
					crayon.fillRect(c * WIDTH + 14, l * HEIGHT + 3, 3, 14);
					crayon.fillRect(c * WIDTH + 3, l * HEIGHT + 13, 14, 2);
					crayon.fillRect(c * WIDTH + 3, l * HEIGHT + 9, 14, 2);
					crayon.fillRect(c * WIDTH + 3, l * HEIGHT + 5, 14, 2);
				}

				if (this.labyrinth.getCellType(l, c) > 7) { // mur

					if ((c + l) % 2 == 0) { // Permet le motif en damier
						crayon.setColor(darkb1);
						crayon.fillRect(c * WIDTH, l * HEIGHT, WIDTH, HEIGHT); // Décalage n°c * L, n°l * H, taille de
																				// cellule L * H
					} else {
						crayon.setColor(darkb2);
						crayon.fillRect(c * WIDTH, l * HEIGHT, WIDTH, HEIGHT); // Décalage n°c * L, n°l * H, taille de
																				// cellule L * H
					}
				}

				if (this.labyrinth.getCellType(l, c) == 8) { // Mur + petite decoration simple
					// Premier carre
					int decoSize = WIDTH / 3;
					int decox = c * WIDTH + WIDTH / 3;
					int decoy = l * HEIGHT + HEIGHT / 3;

					crayon.setColor(Color.blue);
					if (game.getTime() % 50 > 43) {
						crayon.setColor(blue2);
					}
					if (game.getTime() % 50 >= 46 && game.getTime() % 50 <= 47) {
						crayon.setColor(blue3);
					}
					crayon.fillRect(decox, decoy, decoSize, decoSize);

					// Deuxieme carre plus petit qui recouvre le premier -> forme de L
					decoSize = WIDTH / 5;
					decox = c * WIDTH + 2 * WIDTH / 5;
					decoy = l * HEIGHT + 2 * HEIGHT / 5;

					crayon.setColor(darkb2);
					crayon.fillRect(decox, decoy, decoSize, decoSize);
				}
			}
		}
		
		// Dessin de Pacman
		
		if (game.getFlyTime() > 0) { // Skin fantome
			
			// Couleur bordure : alterne orange/jaune, rouge si invincible
			crayon.setColor(Color.orange);
			if (game.getTime() % 10 < 5) {
				crayon.setColor(Color.yellow);
			}
			if (game.getIframes() > 0) {
				crayon.setColor(Color.red);
			}
			crayon.fillOval(pacman.getX() + 1, pacman.getY() + 1, 18, 18); // Bordure
			crayon.setColor(brown);
			crayon.fillOval(pacman.getX() + 3, pacman.getY() + 3, 14, 14); // Corps
			
			// Ecart pattes
			crayon.setColor(Color.orange);
			if (game.getTime() % 10 < 5) {
				crayon.setColor(Color.yellow);
			}
			crayon.fillOval(pacman.getX() + 6, pacman.getY() + 10, 8, 8);
			// OEil gauche
			crayon.setColor(Color.white);
			crayon.fillOval(pacman.getX() + 6, pacman.getY() + 6, 3, 3);
			// OEil droit
			crayon.setColor(Color.white);
			crayon.fillOval(pacman.getX() + 11, pacman.getY() + 6, 3, 3);
		}
		
		else { // Skin par defaut
			// Couleur corps - rouge si invincible, brun sinon
			crayon.setColor(brown); 
			if (game.getIframes() > 0) {
				crayon.setColor(Color.red);
			}
			crayon.fillOval(pacman.getX() + 1, pacman.getY() + 1, 18, 18);
			crayon.setColor(Color.orange);
			crayon.fillOval(pacman.getX() + 3, pacman.getY() + 3, 14, 14);
		}
		
		// Dessin des fantomes
		for (int i=0; i<4; i++) {
			if (ghosts[i].getShow() == true) {
				// Corps, couleur propre a chaque fantome
				if (i==0) {
					crayon.setColor(Color.red);
				}
				if (i==1) {
					crayon.setColor(Color.magenta);
				}
				if (i==2) {
					crayon.setColor(Color.blue);
				}
				if (i==3) {
					crayon.setColor(Color.green);
				}
				
				// Fantome ralenti par piege
				if (ghosts[i].getExtraSlowness() > 10) {
					if (game.getTime() % 20 < 10) {
						crayon.setColor(Color.black);
					}
					else {
						crayon.setColor(Color.darkGray);
					}
				}
				
				crayon.fillOval(ghosts[i].getX() + 3, ghosts[i].getY() + 4, 14, 14);
				
				// Ecart pattes
				crayon.setColor(Color.white);
				crayon.fillOval(ghosts[i].getX() + 6, ghosts[i].getY() + 12, 8, 8);
				// OEil gauche
				crayon.setColor(Color.white);
				crayon.fillOval(ghosts[i].getX() + 6, ghosts[i].getY() + 8, 3, 3);
				// OEil droit
				crayon.setColor(Color.white);
				crayon.fillOval(ghosts[i].getX() + 11, ghosts[i].getY() + 8, 3, 3);
			}
		}
		
		// Affichage du nom de la carte
		crayon.setColor(Color.orange);
		crayon.setFont(new Font("SansSerif", Font.PLAIN, 14));
		crayon.drawString(this.labyrinth.getName(), 0, 15);
		
		// Affichage du score
		crayon.setFont(new Font("Monospaced", Font.BOLD, 20));
		if (game.getScore() >= 50000) {
			crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
			if (game.getTime() % 16 < 8) {
				crayon.setColor(Color.yellow);
			}
		}
		crayon.drawString(String.valueOf(game.getScore()), 5, labyrinth.getHeight() * HEIGHT);
		
		// Affichage du nb de vies
		crayon.setColor(Color.green);
		crayon.setFont(new Font("Monospaced", Font.BOLD, 20));
		crayon.drawString(String.valueOf(game.getLives()), 5, labyrinth.getHeight() * HEIGHT - 20);
		
		// Affichage piege disponible ("E")
		if (game.getTrap() > 0) {
			// Couleur : cycle rouge/orange pour visibilite
			if (game.getTime() % 7 < 5) {
				crayon.setColor(Color.red);
			}
			else {
				crayon.setColor(Color.orange);
			}
			crayon.setFont(new Font("Monospaced", Font.BOLD, 35));
			crayon.drawString("E", 5, labyrinth.getHeight() * HEIGHT - 40);
		}
		
		// ##### Affichage du menu #####
		if (labyrinth.getName() == "Menu") {
			// Titre
			crayon.setColor(Color.cyan);
			crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
			crayon.drawString("PACMAN", 207, 87);
			crayon.drawString("PROJECT", 201, 107);
			
			// Menus
			crayon.setColor(Color.orange);
			crayon.setFont(new Font("Monospaced", Font.PLAIN, 24));
			crayon.drawString("Nouvelle partie", 140, 200);
			crayon.drawString("Commandes", 200, 300);
			crayon.drawString("Quitter", 140, 400);
			
			if (pacman.getCell()[0] == 21 && pacman.getCell()[1] == 14) { // Affichage commandes si Pacman sur case correspondante
				
				crayon.setColor(Color.black);
				crayon.fillRect(0, 0, 500, 220);
				crayon.setColor(Color.white);
				crayon.fillRect(5, 5, 490, 210);
				
				crayon.setColor(brown);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.drawString("Se deplacer", 40, 80);
				
				crayon.setColor(darkb1);
				crayon.fillRect(240, 60, 25, 25);
				crayon.fillRect(270, 60, 25, 25);
				crayon.fillRect(270, 30, 25, 25);
				crayon.fillRect(300, 60, 25, 25);
				
				crayon.fillRect(350, 60, 25, 25);
				crayon.fillRect(380, 60, 25, 25);
				crayon.fillRect(380, 30, 25, 25);
				crayon.fillRect(410, 60, 25, 25);
				
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.setColor(Color.cyan);
				crayon.drawString("Q", 245, 80);
				crayon.drawString("Z", 275, 50);
				crayon.drawString("S", 275, 80);
				crayon.drawString("D", 305, 80);
				
				crayon.drawString("<", 355, 80);
				crayon.drawString("^", 385, 50);
				crayon.drawString("v", 385, 80);
				crayon.drawString(">", 415, 80);
				
				crayon.setColor(brown);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.drawString("Poser un piege disponible", 40, 120);
				
				crayon.setColor(darkb1);
				crayon.fillRect(450, 100, 25, 25);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.setColor(Color.cyan);
				crayon.drawString("E", 455, 120);
				
				crayon.setColor(brown);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.drawString("Retourner au menu", 40, 160);
				
				crayon.setColor(darkb1);
				crayon.fillRect(450, 140, 25, 25);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.setColor(Color.cyan);
				crayon.drawString("M", 455, 160);
				
				crayon.setColor(brown);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.drawString("Revenir au bureau", 40, 200);
				
				crayon.setColor(darkb1);
				crayon.fillRect(450, 180, 25, 25);
				crayon.setFont(new Font("Monospaced", Font.BOLD, 24));
				crayon.setColor(Color.cyan);
				crayon.drawString("B", 455, 200);
			}
		}
		
		// ##### Affichage de l'ecran de victoire
		if (this.winScreenTime > 0) {
			crayon.setColor(darkb2);
			crayon.fillRect(0, 0, 500, 500);
			
			crayon.setColor(Color.orange);
			crayon.setFont(new Font("Monospaced", Font.BOLD, 80));
			crayon.drawString("Victoire !", 20, 180);
			crayon.setFont(new Font("Monospaced", Font.PLAIN, 20));
			crayon.drawString("Nouveau niveau dans", 130, 300);
			crayon.setFont(new Font("Monospaced", Font.BOLD, 80));
			crayon.drawString(String.valueOf(this.winScreenTime / 9 + 1), 215, 375);
			this.winScreenTime = this.winScreenTime - 1;
		}
		// ##### Affichage de l'ecran de defaite
		if (this.loseScreenTime > 0) {
			crayon.setColor(darkb2);
			crayon.fillRect(0, 0, 500, 500);
			
			crayon.setColor(Color.orange);
			crayon.setFont(new Font("Monospaced", Font.BOLD, 80));
			crayon.drawString("GAME OVER", 20, 180);
			crayon.setFont(new Font("Monospaced", Font.PLAIN, 20));
			crayon.drawString("Retour au menu...", 145, 300);
			crayon.setFont(new Font("Monospaced", Font.BOLD, 80));
			crayon.drawString(String.valueOf(this.loseScreenTime / 9 + 1), 215, 375);
			crayon.setFont(new Font("Monospaced", Font.PLAIN, 25));
			crayon.drawString("Score:", 10, 460);
			crayon.drawString(String.valueOf(game.getFinalScore()), 120, 460);
			this.loseScreenTime = this.loseScreenTime - 1;
		}
	}

	// Largeur d'une case (pixels)
	@Override
	public int getWidth() {
		return WIDTH;
	}

	// Hauteur d'une case (pixels)
	@Override
	public int getHeight() {
		return HEIGHT;
	}
	
	// Indique le labyrinthe a afficher
	public void setLabyrinth(Labyrinth newLabyrinth) {
		this.labyrinth = newLabyrinth;
	}
	
	// Afficher ecran victoire
	public void drawWinScreen() {
		this.winScreenTime = 25; // Duree de l'affichage
	}
	
	// Afficher ecran defaite
	public void drawLoseScreen() {
		this.loseScreenTime = 25; // Duree de l'affichage
	}

}
