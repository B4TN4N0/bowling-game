package edu.teamrocket.bowlinggame.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void testPlayerCreation() {
        Player player = new Player("El Pepe");
        assertEquals("El Pepe", player.getName(), "El nombre del jugador debería coincidir.");
    }

    @Test
    void testPlayerHasScorecard() {
        Player player = new Player("Ete Sech");
        assertNotNull(player.getScorecard(), "Cada jugador debe iniciar con una Scorecard propia.");
    }
}
