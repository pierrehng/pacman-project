package model;

import engine.Cmd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class GhostTest {

    private Ghost ghost;
    private Labyrinth labyrinth;
    private PacmanGame game;
    private Pacman pacman;

    @BeforeEach
    public void setUp() {
        // Initialisation d'un fantôme à la position (40, 40) avec visibilité activée et une compétence de 10
        ghost = new Ghost(40, 40, true, 10);

        // Initialisation du labyrinthe et du jeu
        game = new PacmanGame("helpFilePacman.txt", 4);
        labyrinth = new Labyrinth(game);
        pacman = new Pacman(40, 40);
    }
    
    
    @Test
    public void testInitialPosition() {
        // Vérifie la position initiale du fantôme
        assertEquals(40, ghost.getX());
        assertEquals(40, ghost.getY());
    }

    @Test
    public void testSetShow() {
        // Vérifie que le fantôme peut être rendu visible ou invisible
        ghost.setShow(false);
        assertFalse(ghost.getShow());

        ghost.setShow(true);
        assertTrue(ghost.getShow());
    }

    @Test
    public void testMoveLeft() {
        // Déplace le fantôme vers la gauche et vérifie la nouvelle position
        ghost.move(game, Cmd.LEFT, labyrinth);
        assertEquals(20, ghost.getX());
        assertEquals(40, ghost.getY());
    }

    @Test
    public void testExtraSlowness() {
        // Vérifie que la vitesse du fantôme peut être ajustée
        ghost.setExtraSlowness(2);
        assertEquals(2, ghost.getExtraSlowness());
    }

    @Test
    public void testCollisionWithPacman() {
        // Vérifie la détection de collision avec Pacman
        ghost.verifCollision(game, pacman);
        assertEquals(1, game.getLives()); // Pacman perd une vie après la collision
    }

    @Test
    public void testTrapSlowness() {
        // Place le fantôme sur un piège et vérifie que sa vitesse est réduite
        labyrinth.setCellType(2, 2, -2); // Définit un piège à la position (2, 2)
        ghost.setX(2 * 20);
        ghost.setY(2 * 20);

        ghost.verifTrap(game, labyrinth);
        assertEquals(12, ghost.getExtraSlowness());
    }
}
