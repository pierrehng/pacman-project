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
		
		// Pour chaque direction, on annule le deplacement si Pacman est dans un mur alors qu'il ne vole pas, ou bien dans une case interdite (ID 6).
		// Cette variable servira a stocker le type de case (mur ID>5 / interdit ID=6 / autre ID<=5)
		int celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
		
		// Si le joueur vole au dessus d'un mur on lui laisse le temps de sortir. Le générateur compte comme un mur.
		if (game.getFlyTime() == 0 && (celltype > 6 || celltype == 5)) { 
			game.addFlyTime(2);
		}

		switch (commande) {
		case LEFT:
			if (this.getCell()[0] == 0) {
				this.setX(labyrinth.getWidth() * 20); // Le joueur est a la limite gauche -> TP a droite
			}
//			x -= 20;
			this.setX(this.getX() - 20);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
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
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
//				x -= 20;
				this.setX(this.getX() - 20);
			}
			break;

		case UP:
			if (this.getCell()[1] == 0) {
				this.setY(labyrinth.getHeight() * 20); // Le joueur est a la limite haute -> TP en bas
			}
//			y -= 20;
			this.setY(getY() - 20);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
//				y += 20;
				this.setY(getY() + 20);
			}
			break;

		case DOWN:
			if (this.getCell()[1] == labyrinth.getHeight() - 1) {
				this.setY(-20); // Le joueur est a la limite basse -> TP en haut
			}
//			y += 20;
			this.setY(getY() + 20);
			celltype = labyrinth.getCellType(this.getCell()[1], this.getCell()[0]);
			if ((celltype > 5 && game.getFlyTime() == 0) || (celltype == 6)) {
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
			if (this.getCell()[0] == 21 && this.getCell()[1] == 14) {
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

	public void recupBonus(PacmanGame game, Labyrinth labyrinth) {
		int[] posPacman = this.getCell();
			int px = posPacman[0];
			int py = posPacman[1];

			if (labyrinth.getCellType(py, px) == 2) {
				game.gainTrap();
				labyrinth.setCellType(py, px, 0);
			}
			
			if (labyrinth.getCellType(py, px) == 3) {
				game.addFlyTime(Math.max(40 - Math.round(game.getScore()/2500), 5));
				labyrinth.setCellType(py, px, 0);
			}
		}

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
