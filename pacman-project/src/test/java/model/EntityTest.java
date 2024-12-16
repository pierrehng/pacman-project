package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Entity;

class EntityTest {
		
	private Entity entity;

	    @BeforeEach
	    public void setUp() {
	        // Initialisation de l'entité avec un nom et des positions (40, 60)
	        entity = new Entity("TestEntity", 40, 60);
	    }

	    @Test
	    public void testInitialPosition() {
	        // Vérifie que les positions initiales sont correctes
	        assertEquals(40, entity.getX());
	        assertEquals(60, entity.getY());
	    }

	    @Test
	    public void testSetPosition() {
	        // Change les positions et vérifie qu'elles sont mises à jour correctement
	        entity.setX(80);
	        entity.setY(100);
	        assertEquals(80, entity.getX());
	        assertEquals(100, entity.getY());
	    }

	    @Test
	    public void testGetCell() {
	        // Vérifie que le calcul des cellules est correct (WIDTH = 20, HEIGHT = 20)
	        int[] cell = entity.getCell();
	        assertEquals(2, cell[0]); // 40 / 20 = 2
	        assertEquals(3, cell[1]); // 60 / 20 = 3
	    }

	    @Test
	    public void testDisplayCoord() {
	        // Teste l'affichage des coordonnées
	        entity.displayCoord();
	        // Impossible de tester System.out directement avec assert, mais on vérifie l'absence d'erreur
	    }

	    @Test
	    public void testToString() {
	        // Vérifie que la méthode toString retourne la bonne chaîne de caractères
	        String expected = "TestEntity(x = 40, y =60)";
	        assertEquals(expected, entity.toString());
	    }

	    @Test
	    public void testMoveUnsupportedOperation() {
	        // Vérifie que la méthode move lance une exception
	        assertThrows(UnsupportedOperationException.class, () -> {
	            entity.move(null, null, null);
	        });
	    }
	}
