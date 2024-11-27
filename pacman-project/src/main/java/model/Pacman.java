package model;

import engine.Cmd;

public class Pacman extends Entity {

	public Pacman(int x0, int y0) {
		super("Pacman", x0, y0);
	}

	@Override
	public void move(PacmanGame game, Cmd commande, Labyrinth labyrinth) {

		/* ### Affichage console ### */
		System.out.print("Coord Pacman : ");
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

		if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) == 1) { // Le joueur ramasse une gomme
			game.addScore(game.getValGomme());
			labyrinth.setCellType(this.getCell()[1], this.getCell()[0], 0);
		}
		
		
		// ##### Gestion du menu #####
		
		if (labyrinth.getName() == "Menu") {
			if (this.getCell()[0] == 3 && this.getCell()[1] == 9) {
				game.startMap(); // Choix et affichage de la carte pour commencer la partie
			}
			if (this.getCell()[0] == 22 && this.getCell()[1] == 15) {
				// rajouter une image qui présente les commandes du jeu 
				// faire un bouton retour menu 'M'
				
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
	
	// on peut aussi faire :
		// si le perso passe sur une case commune au maps, il récupère un trap
		// qu'il peut déposer et le premier fantome qui passe est immobilisé pendant x
		// frames
		// si trop compliqué faire que le trap reste
		// rajouter un int trap dans pacman set à O et rajouter dans evolve un if sur la
		// position où recup
		// le trap qui change le int à 1 (pas oublié de rajouter les frames pour pas
		// qu'il en prenne plusieurs d'un coup)
		// poser le trap ?
		// nouvelle touche dans controller : E
		// créer une icone
		// et faire la réaction du fantome et faire disparaitre le fantome

	public void recupTrap(PacmanGame game, Labyrinth labyrinth) {
		int[] posPacman = this.getCell();
			int px = posPacman[0];
			int py = posPacman[1];

			if (labyrinth.getCellType(py,px) == 2) { // la sortie des fantomes est pas au meme endroit selon les maps
				game.taketrap();
				labyrinth.setCellType(py, px, 0);
			}
		}

	public void poserTrap(PacmanGame game, Labyrinth labyrinth) {
		int[] posPacman = this.getCell();
		int xtrap = posPacman[0];
		int ytrap = posPacman[1];

		labyrinth.setCellType(ytrap, xtrap, -2);
		game.posetrap();
	}

}
