package start;

import model.Labyrinth;
import model.Pacman;
import model.PacmanController;
import model.PacmanGame;
import engine.GameEngineGraphical;

/**
 * 
 * Lancement du moteur avec le jeu
 */
public class Main {

	public static void main(String[] args) throws InterruptedException {

		PacmanGame game = new PacmanGame("helpFilePacman.txt", 4); // avec par défaut 4 fantomes
		System.out.println("GhostCount = " + game.getghostCount());
		Labyrinth labyrinth = new Labyrinth(game, "Menu");

		PacmanController controller = new PacmanController(game);

		// classe qui lance le moteur de jeu generique
		GameEngineGraphical engine = new GameEngineGraphical(game, game.getPainter(), controller);
		engine.run();
		
	}

}
