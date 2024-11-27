/* Ceci est un test :D*/

package start;


import model.Labyrinth;
import model.Pacman;
import model.PacmanPainter;
import engine.GameEngineGraphical;
import model.PacmanPainter;
import model.PacmanController;
import model.PacmanGame;

/**
 * lancement du moteur avec le jeu
 */
public class Main {

	public static void main(String[] args) throws InterruptedException {

		// creation du jeu particulier et de son afficheur
		Pacman pacman = new Pacman(20, 20);
		
		PacmanGame game = new PacmanGame("helpFilePacman.txt");
		Labyrinth labyrinth = new Labyrinth(game, "Menu");
		
		PacmanController controller = new PacmanController(game);
		
		// classe qui lance le moteur de jeu generique
		GameEngineGraphical engine = new GameEngineGraphical(game, game.getPainter(), controller);
		engine.run();
	}

}
