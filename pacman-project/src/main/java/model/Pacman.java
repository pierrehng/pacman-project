package model;

import engine.Cmd;

public class Pacman extends Entity {

	public Pacman(int x0, int y0) {
		super("Pacman", x0, y0);
	}

//	/**
//	 * Obtenir la position de Pacman dans le tableau
//	 * 
//	 * @return
//	 */
//	public int[] getCell() {
//		int[] cell = new int[2];
//		cell[0] = this.getY() / 20; // Numero de ligne donc position verticale
//		cell[1] = this.getX() / 20; // Numero de colonne donc position horizontale
//		return cell;
//	}

	@Override
	public void move(PacmanGame game, Cmd commande, Labyrinth labyrinth) {

		/* ### Affichage ### */
		System.out.print("Coord cellule : ");
		System.out.print(this.getCell()[1] + "/" + labyrinth.getHeight());
		System.out.print(" ");
		System.out.print(this.getCell()[0] + "/" + labyrinth.getWidth() + "\n");
		this.displayCoord();
		System.out.println("Score = " + game.getScore());
		/* ################# */

		switch (commande) {

		case LEFT:
			if (this.getCell()[0] == 0) {
//				x = (labyrinth.getWidth()) * 20; // Le joueur est a la limite gauche -> TP a droite
				this.setX(labyrinth.getWidth() * 20); // Le joueur est a la limite gauche -> TP a droite
			}
//			x -= 20;
			this.setX(this.getX() - 20);
			if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 5) {
//				x += 20;
				this.setX(this.getX() + 20);
			}
			break;

		case RIGHT:
			if (this.getCell()[0] == labyrinth.getWidth() - 1) { // Le joueur est a la limite droite -> TP a gauche
//				x = -20;
				this.setX(-20);
			}
//			x += 20;
			this.setX(this.getX() + 20);
			if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 5) {
//				x -= 20;
				this.setX(this.getX() - 20);
			}
			break;

		case UP:
			if (this.getCell()[1] == 0) {
//				y = (labyrinth.getHeight()) * 20; // Le joueur est a la limite haute -> TP en bas
				this.setY(labyrinth.getHeight() * 20); // Le joueur est a la limite haute -> TP en bas
			}
//			y -= 20;
			this.setY(getY() - 20);
			if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 5) {
//				y += 20;
				this.setY(getY() + 20);
			}
			break;

		case DOWN:
			if (this.getCell()[1] == labyrinth.getHeight() - 1) {
//				y = -20; // Le joueur est a la limite basse -> TP en haut
				this.setY(-20); // Le joueur est a la limite basse -> TP en haut
			}
//			y += 20;
			this.setY(getY() + 20);
			if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 5) {
//				y -= 20;
				this.setY(getY() - 20);
			}
			break;
		default: // IDLE
			break;
		}

		if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) == 1) {
			game.addScore(50);
			labyrinth.setCellType(this.getCell()[1], this.getCell()[0], 0);
		}
		
		
		// ##### Gestion du menu #####
		
		if (labyrinth.getName() == "Menu") {
			if (this.getCell()[0] == 3 && this.getCell()[1] == 9) {
				game.startMap(); // Choix et affichage de la carte pour commencer la partie
			}
			else if (this.getCell()[0] == 3 && this.getCell()[1] == 19) {
				System.exit(0);
			}
		}
		
		// Detection de victoire
		
		if (game.getScore() >= labyrinth.getGoal()) {
			game.win();
		}
	}

}
