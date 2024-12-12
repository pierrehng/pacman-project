package model;

import engine.Cmd;
import static model.PacmanPainter.HEIGHT;  // Importation statique de HEIGHT = 20
import static model.PacmanPainter.WIDTH;  // Importation statique de WIDTH = 20
import java.util.Random;

public class Ghost extends Entity {

	private Boolean show;
	private int skill; // Inversement proportionnel a la probabilite qu'il se trompe de chemin
	private int extraSlowness;
	private String commandeGhost = "IDLE";
	
	public Ghost(int x0, int y0, Boolean show, int skill) {
		super("Ghost", x0, y0);
		this.show = show;
		this.skill = skill;
		this.extraSlowness = 0;
	}

	// Fonction auxiliaire pour le choix de la commmande du fantome
	// Determine si un String appartient ou non a un String[]
	private Boolean contient(String[] tab, String str) {
		for (int i = 0; i < tab.length; i++) {
			if (tab[i] == str) {
				return true;
			}
		}
		return false;
	}

	// fonction de déplacement des fantômes. Mur + algo de suivi
	public String choixCommandeGhost(PacmanGame game, String commandeActuelle, Labyrinth labyrinth) {

		int[] posGhost = this.getCell();
		int gx = posGhost[0];
		int gy = posGhost[1];

		if (gx >= 1 && gx <= 24 & gy >= 1 && gy <= 23) {

			// On commence par determiner les directions illegales : pas de retour en
			// arriere / mur / sortie de carte

			// Retour en arriere = direction illegale
			String[] illegalDir = { "IDLE", "IDLE", "IDLE", "IDLE", "IDLE" };

			if (commandeActuelle == "UP") {
				illegalDir[0] = "DOWN";
			} else if (commandeActuelle == "DOWN") {
				illegalDir[0] = "UP";
			} else if (commandeActuelle == "LEFT") {
				illegalDir[0] = "RIGHT";
			} else if (commandeActuelle == "RIGHT") {
				illegalDir[0] = "LEFT";
			} else {
				illegalDir[0] = "IDLE";
			}

			// Cas bord de carte ou mur = direction illegale
			if (labyrinth.getCellType(gy, gx + 1) > 7 || gx + 1 >= 24) {
				illegalDir[1] = "RIGHT";
			}
			if (labyrinth.getCellType(gy + 1, gx) > 7 || gy + 1 >= 23) {
				illegalDir[2] = "DOWN";
			}
			if (labyrinth.getCellType(gy, gx - 1) > 7 || gx - 1 <= 0) {
				illegalDir[3] = "LEFT";
			}
			if (labyrinth.getCellType(gy - 1, gx) > 7 || gy - 1 <= 0) {
				illegalDir[4] = "UP";
			}

			// On cherche ensuite à se rapprocher de Pacman
			Pacman pacman = game.getPacman();
			int[] posPacman = pacman.getCell();
			int px = posPacman[0];
			int py = posPacman[1];

			int dx = gx - px; // Distance horizontale à Pacman
			int dy = gy - py; // Distance verticale à Pacman

			String[] prio = { "IDLE", "IDLE", "IDLE", "IDLE", "IDLE" };

			if (Math.abs(dx) >= Math.abs(dy)) {
				if (dx >= 0 && dy >= 0) {
					prio = new String[] { "LEFT", "UP", "DOWN", "RIGHT", "IDLE" };
				} else if (dx >= 0 && dy <= 0) {
					prio = new String[] { "LEFT", "DOWN", "UP", "RIGHT", "IDLE" };
				} else if (dx <= 0 && dy >= 0) {
					prio = new String[] { "RIGHT", "UP", "DOWN", "LEFT", "IDLE" };
				} else if (dx <= 0 && dy <= 0) {
					prio = new String[] { "RIGHT", "DOWN", "UP", "LEFT", "IDLE" };
				}
			}

			else if (Math.abs(dy) >= Math.abs(dx)) {
				if (dy >= 0 && dx >= 0) {
					prio = new String[] { "UP", "LEFT", "RIGHT", "DOWN", "IDLE" };
				} else if (dy >= 0 && dx <= 0) {
					prio = new String[] { "UP", "RIGHT", "LEFT", "DOWN", "IDLE" };
				} else if (dy <= 0 && dx >= 0) {
					prio = new String[] { "DOWN", "LEFT", "RIGHT", "UP", "IDLE" };
				} else if (dy <= 0 && dx <= 0) {
					prio = new String[] { "DOWN", "RIGHT", "LEFT", "UP", "IDLE" };
				}
			}

			// Choix final de la direction

			// Affichage debug /////////////////////
			// for (int i=0; i<5; i++) {
			// System.out.print(illegalDir[i]);
			// System.out.print(" ");
			// }
			//////////////////////////////////

			int erreur = 0;

			// Erreur desactivee si les fantomes doivent sortir du spawner
			if (game.getTime() > 30 && game.getTime() < 100) { // Les fantomes doivent sortir du spawner
				prio[0] = "UP";
				prio[1] = "LEFT";
				prio[2] = "RIGHT";
			}
			// Sinon, roll erreur
			else {
				Random rand = new Random();
				erreur = rand.nextInt(25 * skill / Math.max(1, Math.abs(dx) + Math.abs(dy))); // Plus Pacman est loin,
																								// moins les fantomes
																								// sont precis (cela
																								// depend aussi de leur
																								// skill)
			}

			// Si erreur : on privilégie une direction qui éloigne de Pacman
			if (erreur == 1) {
				for (int i = 4; i >= 0; i--) {
					if (contient(illegalDir, prio[i]) == false) {
						return prio[i];
					}
				}
			}

			// Sinon : on privilégie une direction qui rapproche de Pacman
			else {
				for (int i = 0; i < 5; i++) {
					if (contient(illegalDir, prio[i]) == false) {
						return prio[i];
					}
				}
			}
			return "IDLE"; // ne devrait pas se produire sauf bug
		} else {
			return "IDLE"; // Cas ou le fantome est a l'extremite de la carte
		}
	}

	@Override
	public void move(PacmanGame game, Cmd commande, Labyrinth labyrinth) {

		if (game.getTime() % (2 + this.extraSlowness) == 0) { // Activation du deplacement ou non selon vitesse du
																// fantome et temps actuel
			/* ### Affichage ### */
			// System.out.print("Coord Ghost : ");
			// System.out.print(this.getCell()[1] + "/" + labyrinth.getHeight());
			// System.out.print(" ");
			// System.out.print(this.getCell()[0] + "/" + labyrinth.getWidth() + "\n");
			// this.displayCoord();
			/* ################# */

			commandeGhost = choixCommandeGhost(game, commandeGhost, labyrinth);
			switch (commandeGhost) {

			case "LEFT":
				if (this.getCell()[0] == 0) { // A GARDER
					// x = (labyrinth.getWidth()) * 20; // Le ghost est a la limite gauche -> TP a
					// droite
					this.setX(labyrinth.getWidth() * WIDTH); // Le ghost est a la limite gauche -> TP a droite
				}
				// x -= 20;
				this.setX(this.getX() - WIDTH);
				if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 7) {
					// x += 20;
					this.setX(this.getX() + WIDTH);
				}
				break;

			case "RIGHT":
				if (this.getCell()[0] == labyrinth.getWidth() - 1) { // Le ghost est a la limite droite -> TP a gauche
					// x = -20;
					this.setX(-WIDTH);
				}
				// x += 20;
				this.setX(this.getX() + WIDTH);
				if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 7) {
					// x -= 20;
					this.setX(this.getX() - WIDTH);
				}
				break;

			case "UP":
				if (this.getCell()[1] == 0) {
					// y = (labyrinth.getHeight()) * 20; // Le ghost est a la limite haute -> TP en
					// bas
					this.setY(labyrinth.getHeight() * HEIGHT); // Le ghost est a la limite haute -> TP en bas
				}
				// y -= 20;
				this.setY(getY() - HEIGHT);
				if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 7) {
					// y += 20;
					this.setY(getY() + HEIGHT);
				}
				break;

			case "DOWN":
				if (this.getCell()[1] == labyrinth.getHeight() - 1) {
					// y = -20; // Le ghost est a la limite basse -> TP en haut
					this.setY(-HEIGHT); // Le ghost est a la limite basse -> TP en haut
				}
				// y += 20;
				this.setY(getY() + HEIGHT);

				if (labyrinth.getCellType(this.getCell()[1], this.getCell()[0]) > 7) {
					// y -= 20;
					this.setY(getY() - HEIGHT);
				}
				break;
			default: // IDLE
				break;
			}
		}
	}

	// Fantome visible ?
	public void setShow(Boolean show) {
		this.show = show;
	}

	public boolean getShow() {
		return this.show;
	}

	// Pour reduire vitesse du fantome
	public void setExtraSlowness(int extraSlownessValue) {
		this.extraSlowness = extraSlownessValue;
	}

	public int getExtraSlowness() {
		return this.extraSlowness;
	}

	// Fantome au contact de Pacman ?
	public void verifCollision(PacmanGame game, Pacman pacman) {
		if (this.getShow() == true) {
			int[] posGhost = this.getCell();
			int gx = posGhost[0];
			int gy = posGhost[1];

			int[] posPacman = pacman.getCell();
			int px = posPacman[0];
			int py = posPacman[1];

			if (px == gx && py == gy && game.getIframes() == 0) {
				game.loseLife();
				game.setIframes(15);
				// problème de détection quand les fantomes et pacman échange de place
				// faire une détectection sur position avant vs position mtn
				// Comment on a accès à la position précédente ?

			}
		}
	}

	// Fantome au contact d'un piege ?
	public void verifTrap(PacmanGame game, Labyrinth labyrinth) {
		int[] posGhost = this.getCell();
		int gx = posGhost[0];
		int gy = posGhost[1];
		if (labyrinth.getCellType(gy, gx) == -2) {
			this.setExtraSlowness(12);
			labyrinth.setCellType(gy, gx, 0);
		}
	}

}
