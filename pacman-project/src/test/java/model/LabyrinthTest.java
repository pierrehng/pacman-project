package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LabyrinthTest {

    private Labyrinth labyrinth;
    private PacmanGame game;

    @BeforeEach
    public void setUp() {
        // Initialisation du jeu PacmanGame et du labyrinthe
        game = new PacmanGame("helpFilePacman.txt", 4);
        labyrinth = new Labyrinth(game);
    }

    @Test
    public void testInitialCellType() {
        // Vérifie que la cellule à une position donnée a le bon type initial
        int cellType = labyrinth.getCellType(0, 0);
        assertEquals(9, cellType, "La cellule (0, 0) devrait être un mur avec le type 9.");
    }

    @Test
    public void testSetCellType() {
        // Modifie le type de la cellule et vérifie le changement
        labyrinth.setCellType(1, 1, 2);
        int cellType = labyrinth.getCellType(1, 1);
        assertEquals(2, cellType, "La cellule (1, 1) devrait maintenant être de type 2.");
    }

    @Test
    public void testGetSpawnerCell() {
        // Vérifie que les coordonnées du spawner sont correctement retournées
        int[] spawner = labyrinth.getSpawnerCell();
        assertNotNull(spawner, "Le spawner ne devrait pas être null.");
        assertEquals(13, spawner[0], "La coordonnée X du spawner devrait être 13.");
        assertEquals(12, spawner[1], "La coordonnée Y du spawner devrait être 12.");
    }

    @Test
    public void testGetMapName() {
        // Vérifie que le nom du labyrinthe est initialisé correctement
        String name = labyrinth.getName();
        assertNotNull(name, "Le nom du labyrinthe ne devrait pas être null.");
    }
}
