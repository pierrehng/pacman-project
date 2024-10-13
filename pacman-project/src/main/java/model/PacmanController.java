package model;

import java.awt.event.KeyEvent;

import engine.Cmd;
import engine.GameController;

/**
 * 
 * controleur de type KeyListener
 * 
 */
public class PacmanController implements GameController {

	/**
	 * commande en cours
	 */
	private Cmd commandeEnCours;

	/**
	 * construction du controleur par defaut le controleur n'a pas de commande
	 */
	public PacmanController() {
		this.commandeEnCours = Cmd.IDLE;
	}

	/**
	 * quand on demande les commandes, le controleur retourne la commande en cours
	 * 
	 * @return commande faite par le joueur
	 */
	public Cmd getCommand() {
		return this.commandeEnCours;
	}

	@Override
	/**
	 * met a jour les commandes en fonctions des touches appuyees
	 */
	public void keyPressed(KeyEvent e) {
//		KeyEvent.VK_DOWN
		switch (e.getKeyChar()) {
		// si on appuie sur 'q',commande joueur est gauche
		case 'Z':
			this.commandeEnCours = Cmd.UP;
			break;
		case 'S':
			this.commandeEnCours = Cmd.DOWN;
			break;

		case 'D':
			this.commandeEnCours = Cmd.RIGHT;
			break;

		case 'Q':
			this.commandeEnCours = Cmd.LEFT;
			break;
		}

	}

	@Override
	/**
	 * met a jour les commandes quand le joueur relache une touche
	 */
	public void keyReleased(KeyEvent e) {
		this.commandeEnCours = Cmd.IDLE;
	}

	@Override
	/**
	 * ne fait rien
	 */
	public void keyTyped(KeyEvent e) {

	}

}
