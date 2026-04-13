package edu.teamrocket.bowlinggame.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("El Pepe");
    }

    @Test
    void testPlayerCreation() {
        assertNotNull(player);
        assertEquals("El Pepe", player.getName());
    }
}
