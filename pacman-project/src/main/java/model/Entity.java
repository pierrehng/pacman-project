package model;

import engine.Cmd;
import static model.PacmanPainter.HEIGHT;  // Importation statique de HEIGHT = 20
import static model.PacmanPainter.WIDTH;  // Importation statique de WIDTH = 20

/**
 * Super classe Entity Sous classe : Pacman, Ghost
 */
public class Entity {
	private String name; // nom de l'entite
	private int x; // position x en pixel
	private int y; // position y en pixel

	public Entity(String name, int x0, int y0) {
		this.name = name;
		this.x = x0;
		this.y = y0;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public String getName() {
		return name;
	}

	/**
	 * Retourne la cellule de l'entite dans le labyrinthe
	 * 
	 * @return [xcell, ycell]
	 */
	public int[] getCell() {
		int[] cell = new int[2];
		cell[0] = this.x / WIDTH; // Numero de colonne donc position horizontale
		cell[1] = this.y / HEIGHT; // Numero de ligne donc position verticale
		return cell;
	}

	/**
	 * Affiche les coordonnees exacte de l'entite
	 */
	public void displayCoord() {
		System.out.println("(x,y) = (" + this.x + "," + this.y + ")");
	}

	/**
	 * Affiche les coordonnees de la cellule de l'entite sur le labyrinthe
	 */
	public void displayCell() {
		System.out.println("(ligne,colonne) = (" + this.x / WIDTH + "," + this.y / HEIGHT + ")");
	}

	@Override
	public String toString() {
		return this.name + "(x = " + this.x + ", y =" + this.y + ")";
	}

	/**
	 * Deplace l'entite dans le labyrinthe. Par defaut, elle n'est pas encore
	 * implementee. C'est une methode abstraire en realite. Elle doit etre redefinie
	 * dans les sous classes de Entity
	 * 
	 * @param game      le jeu
	 * @param commande  la commande
	 * @param labyrinth le labyrinthe
	 */
	public void move(PacmanGame game, Cmd commande, Labyrinth labyrinth) {
		throw new UnsupportedOperationException("move() n'est pas encore implémenté.");
	}
}
