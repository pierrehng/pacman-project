package engine;

import java.awt.event.KeyListener;

/**
 * 
 * Controleur qui envoie des commandes au jeu
 * 
 */
public interface GameController extends KeyListener {

	/**
	 * Quand on demande les commandes, le controleur retourne la commande en cours
	 * 
	 * @return commande faite par le joueur
	 */
	public Cmd getCommand();

}
