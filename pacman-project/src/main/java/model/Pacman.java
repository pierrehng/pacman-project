package model;

import engine.Cmd;
import static model.PacmanPainter.HEIGHT;  // Importation statique de HEIGHT = 20
import static model.PacmanPainter.WIDTH;  // Importation statique de WIDTH = 20


public class Pacman extends Entity {

	public Pacman(int x0, int y0) {
		super("Pacman", x0, y0);
	}

	@Override
	public void move(PacmanGame game, Cmd commande, Labyrinth labyrinth) {
		
		/* ### Affichage console ### */
		System.out.print("Coord Pacman : " + this.getCell()[1] + "/" + labyrinth.getHeight() + " ");
		System.out.print(this.getCell()[0] + "/" + labyrinth.getWidth() + "\n");
		this.displayCoord();
		this.displayCell();
		System.out.println("Score = " + game.getScore());
		/* ################# */

		// Pour chaque direction, on annule le deplacement si Pacman est dans un mur
		// alors qu'il ne vole pas, ou bien dans une case interdite (ID 6).
		// Cette variable servira a stocker le type de case (mur ID>5 / interdit ID=6 /
		// autre ID<=5)
		int celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);

		// Si le joueur vole au dessus d'un mur on lui laisse le temps de sortir. Le
		// générateur compte comme un mur.
		if (game.getFlyTime() == 0 && (celltype > 6 || celltype == 5)) {
			game.addFlyTime(2);
		}

		// Deplacement :
		switch (commande) {
		case LEFT:
			if (this.getCell()[0] == 0) {
				this.setX(labyrinth.getWidth() * WIDTH); // Le joueur est a la limite gauche -> TP a droite
			}
//			x -= 20;
			this.setX(this.getX() - WIDTH);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
//				x += 20;
				this.setX(this.getX() + WIDTH);
			}
			break;

		case RIGHT:
			if (this.getCell()[0] == labyrinth.getWidth() - 1) { // Le joueur est a la limite droite -> TP a gauche
//				x = -20;
				this.setX(-WIDTH);
			}
//			x += 20;
			this.setX(this.getX() + WIDTH);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
//				x -= 20;
				this.setX(this.getX() - WIDTH);
			}
			break;

		case UP:
			if (this.getCell()[1] == 0) {
				this.setY(labyrinth.getHeight() * HEIGHT); // Le joueur est a la limite haute -> TP en bas
			}
//			y -= 20;
			this.setY(getY() - HEIGHT);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
//				y += 20;
				this.setY(getY() + HEIGHT);
			}
			break;

		case DOWN:
			if (this.getCell()[1] == labyrinth.getHeight() - 1) {
				this.setY(-HEIGHT); // Le joueur est a la limite basse -> TP en haut
			}
//			y += 20;
			this.setY(getY() + HEIGHT);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
//				y -= 20;
				this.setY(getY() - HEIGHT);
			}
			break;
		default: // IDLE
			break;
		}

		if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) == 1) { // Le joueur ramasse une gomme apres
																				// deplacement
			game.addScore(game.getValGomme());
			labyrinth.setCellType(this.getCell()[1], this.getCell()[0], 0);
		}

		// ##### Gestion du menu #####

		if (labyrinth.getName() == "Menu") {
			if (this.getCell()[0] == 3 && this.getCell()[1] == 9) {
				game.startMap(); // Choix et affichage de la carte pour commencer la partie
			}

			// La gestion de l'affichage des commandes est dans PacmanPainter.java

			else if (this.getCell()[0] == 3 && this.getCell()[1] == 19) {
				System.exit(0); // Fermeture de la fen�tre
			}
		}

		// Detection de victoire

		if (game.getScore() >= labyrinth.getGoal()) {
			game.win();
		}
	}

	// Verification contact avec piege/echelle
	public void recupBonus(PacmanGame game, Labyrinth labyrinth) {
		int[] posPacman = this.getCell();
		int px = posPacman[0];
		int py = posPacman[1];

		if (labyrinth.getCellType(py, px) == 2) {
			game.gainTrap();
			labyrinth.setCellType(py, px, 0);
		}

		if (labyrinth.getCellType(py, px) == 3) {
			game.addFlyTime(Math.max(40 - Math.round(game.getScore() / 2500), 5));
			labyrinth.setCellType(py, px, 0);
		}
	}

	// Pose un piege sur la case actuelle si ce n'est pas deja fait
	public void poserTrap(PacmanGame game, Labyrinth labyrinth) {
		int[] posPacman = this.getCell();
		int xtrap = posPacman[0];
		int ytrap = posPacman[1];

		if (labyrinth.getCellType(ytrap, xtrap) != -2) {
			labyrinth.setCellType(ytrap, xtrap, -2);
			game.useTrap();
		}
	}

}
