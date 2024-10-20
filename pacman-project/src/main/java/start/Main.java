/* Ceci est un test :D*/

package start;

import model.Labyrinth;
import model.Pacman;
import model.PacmanPainter;
import engine.GameEngineGraphical;
import model.PacmanController;
import model.PacmanGame;

/**
 * lancement du moteur avec le jeu
 */
public class Main {

	public static void main(String[] args) throws InterruptedException {

		// creation du jeu particulier et de son afficheur
		PacmanGame game = new PacmanGame("helpFilePacman.txt");
		Labyrinth labyrinth = new Labyrinth();
		PacmanPainter painter = new PacmanPainter(labyrinth, game.getPacman());
		PacmanController controller = new PacmanController();
		
		// classe qui lance le moteur de jeu generique
		GameEngineGraphical engine = new GameEngineGraphical(game, painter, controller);
		engine.run();
	}

}
