package model;

import java.awt.event.KeyEvent;

import engine.Cmd;
import engine.GameController;

/**
 * 
 * Controleur de type KeyListener
 * 
 */
public class PacmanController implements GameController {

	private PacmanGame game;
	/**
	 * Commande en cours
	 */
	private Cmd commandeEnCours;

	/**
	 * Construction du controleur par defaut le controleur n'a pas de commande
	 */
	public PacmanController(PacmanGame game) {
		this.commandeEnCours = Cmd.IDLE;
		this.game = game;
	}

	/**
	 * Quand on demande les commandes, le controleur retourne la commande en cours
	 * 
	 * @return commande faite par le joueur
	 */
	public Cmd getCommand() {
		return this.commandeEnCours;
	}

	@Override
	/**
	 * Met a jour les commandes en fonction des touches appuyees
	 */
	public void keyPressed(KeyEvent e) {
//		KeyEvent.VK_DOWN
		switch (e.getKeyCode()) {
		// si on appuie sur 'q' ou 'Q', la commande joueur est gauche
		case 'q':
		case 'Q':
			this.commandeEnCours = Cmd.LEFT;
			break;
		// Si on appuie sur 'd' ou 'D', la commande joueur est droite
		case 'd':
		case 'D':
			this.commandeEnCours = Cmd.RIGHT;
			break;
		// Si on appuie sur 'z' ou 'Z', la commande joueur est haut
		case 'z':
		case 'Z':
			this.commandeEnCours = Cmd.UP;
			break;
		// Si on appuie sur 's' ou 'S', la commande joueur est bas
		case 's':
		case 'S':
			this.commandeEnCours = Cmd.DOWN;
			break;
		// Si on appuie sur touche du haut, la commande joueur est bas
		case KeyEvent.VK_UP:
			this.commandeEnCours = Cmd.UP;
			break;
		// Si on appuie sur touche du bas, la commande joueur est bas
		case KeyEvent.VK_DOWN:
			this.commandeEnCours = Cmd.DOWN;
			break;
		// Si on appuie sur touche du gauche, la commande joueur est à gauche
		case KeyEvent.VK_LEFT:
			this.commandeEnCours = Cmd.LEFT;
			break;
		// Si on appuie sur touche du droite, la commande joueur est à droite
		case KeyEvent.VK_RIGHT:
			this.commandeEnCours = Cmd.RIGHT;
			break;
		// Touche pour poser le trap
		case 'e':
		case 'E':
			this.commandeEnCours = Cmd.E;
			break;
		// Touche pour retourner au menu
 		case 'm':
 		case 'M':
 			game.returnMenu();
 			break;
 		case 'b':
 		case 'B':
 			this.commandeEnCours = Cmd.B;
 			System.exit(0);
 			break;
		}

	}

	@Override
	/**
	 * Met a jour les commandes quand le joueur relache une touche
	 */
	public void keyReleased(KeyEvent e) {
		this.commandeEnCours = Cmd.IDLE;
	}

	@Override
	/**
	 * Ne fait rien
	 */
	public void keyTyped(KeyEvent e) {

	}

}
