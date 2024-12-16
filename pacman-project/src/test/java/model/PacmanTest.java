package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import engine.Cmd;

public class PacmanTest {

    private Pacman pacman;
    private PacmanGame game;
    private Labyrinth labyrinth;

    @BeforeEach
    public void setUp() {
        // Initialise Pacman à la position (40, 40)
        pacman = new Pacman(40, 40);

        // Initialise le jeu avec un fichier fictif et 4 fantômes
        game = new PacmanGame("helpFilePacman.txt", 4);

        // Initialise le labyrinthe avec une taille de 25x25
        labyrinth = new Labyrinth(game);
    }

    @Test
    public void testInitialPosition() {
        // Vérifie que la position initiale de Pacman est correcte
        assertEquals(40, pacman.getX(), "X Pacman");
        assertEquals(40, pacman.getY(), "Y Pacman");
    }

    @Test
    public void testMoveLeft() {
        // Déplace Pacman vers la gauche et vérifie sa nouvelle position
        pacman.move(game, Cmd.LEFT, labyrinth);
        assertEquals(20, pacman.getX());
        assertEquals(40, pacman.getY());
    }

    @Test
    public void testMoveRight() {
        // Déplace Pacman vers la droite et vérifie sa nouvelle position
        pacman.move(game, Cmd.RIGHT, labyrinth);
        assertEquals(60, pacman.getX());
        assertEquals(40, pacman.getY());
    }

    @Test
    public void testMoveUp() {
        // Déplace Pacman vers le haut et vérifie sa nouvelle position
        pacman.move(game, Cmd.UP, labyrinth);
        assertEquals(40, pacman.getX());
        assertEquals(20, pacman.getY());
    }

    @Test
    public void testMoveDown() {
        // Déplace Pacman vers le bas et vérifie sa nouvelle position
        pacman.move(game, Cmd.DOWN, labyrinth);
        assertEquals(40, pacman.getX());
        assertEquals(60, pacman.getY());
    }

    @Test
    public void testCollectGum() {
        // Place une gomme à la position actuelle de Pacman
        labyrinth.setCellType(pacman.getCell()[1], pacman.getCell()[0], 1);

        // Déplace Pacman pour collecter la gomme
        pacman.move(game, Cmd.IDLE, labyrinth);

        // Vérifie que le score a augmenté
        assertEquals(game.getValGomme(), game.getScore());
    }

    @Test
    public void testPoseTrap() {
        // Donne un piège à Pacman
        game.gainTrap();

        // Pose le piège à la position actuelle de Pacman
        pacman.poserTrap(game, labyrinth);

        // Vérifie que la cellule contient un piège (-2)
        assertEquals(-2, labyrinth.getCellType(pacman.getCell()[1], pacman.getCell()[0]));

        // Vérifie que le nombre de pièges a diminué
        assertEquals(0, game.getTrap());
    }
}
