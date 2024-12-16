package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import engine.Cmd;

public class PacmanGameTest {

    private PacmanGame game;

    @BeforeEach
    public void setUp() {
        // Initialisation de PacmanGame avec un fichier source fictif et 4 fantômes
        game = new PacmanGame("helpFilePacman.txt", 4);
    }

    @Test
    public void testInitialPacmanPosition() {
        // Vérifie que Pacman est initialisé à la position (20, 20)
        assertEquals(20, game.getPacman().getX());
        assertEquals(20, game.getPacman().getY());
    }

    @Test
    public void testPacmanMoveLeft() {
        // Déplace Pacman vers la gauche et vérifie sa nouvelle position
        game.evolve(Cmd.RIGHT);
        assertEquals(40, game.getPacman().getX());
        assertEquals(20, game.getPacman().getY());
    }

    @Test
    public void testLoseLife() {
        // Simule la perte d'une vie et vérifie le nombre de vies restantes
        game.loseLife();
        assertEquals(1, game.getLives());
    }

    @Test
    public void testAddScore() {
        // Ajoute des points au score et vérifie le score actuel
        game.addScore(100);
        assertEquals(100, game.getScore());
    }

    @Test
    public void testGameOver() {
        // Simule la perte de toutes les vies et vérifie que le jeu se termine
        game.loseLife();
        game.loseLife();
        assertEquals(0, game.getLives());
    }

    @Test
    public void testTrapFunctionality() {
        // Ajoute un piège et vérifie le nombre de pièges disponibles
        game.gainTrap();
        assertEquals(1, game.getTrap());

        game.useTrap();
        assertEquals(0, game.getTrap());
    }
}
