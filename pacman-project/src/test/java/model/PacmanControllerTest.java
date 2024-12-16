package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.event.KeyEvent;
import engine.Cmd;

public class PacmanControllerTest {

    private PacmanGame game;
    private PacmanController controller;

    @BeforeEach
    public void setUp() {
        // Initialise le jeu et le contrôleur
        game = new PacmanGame("helpFilePacman.txt", 4);
        controller = new PacmanController(game);
    }

    @Test
    public void testInitialCommand() {
        // Vérifie que la commande initiale est IDLE
        assertEquals(Cmd.IDLE, controller.getCommand());
    }

    @Test
    public void testKeyPressedLeft() {
        // Simule l'appui sur la touche 'Q'
        controller.keyPressed(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_Q, 'q'));
        assertEquals(Cmd.LEFT, controller.getCommand());
    }

    @Test
    public void testKeyPressedRight() {
        // Simule l'appui sur la touche 'D'
        controller.keyPressed(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_D, 'd'));
        assertEquals(Cmd.RIGHT, controller.getCommand());
    }

    @Test
    public void testKeyPressedUp() {
        // Simule l'appui sur la touche 'Z'
        controller.keyPressed(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_Z, 'z'));
        assertEquals(Cmd.UP, controller.getCommand());
    }

    @Test
    public void testKeyPressedDown() {
        // Simule l'appui sur la touche 'S'
        controller.keyPressed(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_S, 's'));
        assertEquals(Cmd.DOWN, controller.getCommand());
    }

    @Test
    public void testKeyReleased() {
        // Simule le relâchement d'une touche
        controller.keyPressed(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_Q, 'q'));
        assertEquals(Cmd.LEFT, controller.getCommand());

        controller.keyReleased(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_Q, 'q'));
        assertEquals(Cmd.IDLE, controller.getCommand());
    }

    @Test
    public void testReturnToMenu() {
        // Simule l'appui sur la touche 'M' pour retourner au menu
        controller.keyPressed(new KeyEvent(new java.awt.Label(), KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_M, 'm'));
        // Pas de commande attendue après un retour au menu, on vérifie juste que l'appel ne plante pas
        assertEquals(Cmd.IDLE, controller.getCommand());
    }
}
