package edu.teamrocket.bowlinggame.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScorecardTest {
    private Scorecard scorecard;
    @BeforeEach

    void setUp() {
        scorecard = new Scorecard();
    }

    @Test
    void testAddFrame() {
        Frame frame1 = new Frame(1);
        frame1.addRoll(4);
        frame1.addRoll(5);
        scorecard.addFrame(frame1);
        assertNotNull(scorecard.getFrames()[0], "El primer cuadro debería haberse agregado a la Scorecard.");
    }

    @Test
    void testCalculateTotalScore() {
        Frame frame1 = new Frame(1);
        frame1.addRoll(4);
        frame1.addRoll(5);
        scorecard.addFrame(frame1);
        Frame frame2 = new Frame(2);
        frame2.addRoll(3);
        frame2.addRoll(6);
        scorecard.addFrame(frame2);
        assertEquals(18, scorecard.calculateTotalScore(), "La puntuación total debería ser la suma de los cuadros agregados.");
    }

    @Test
    void testSetAndGetPlayer() {
        Player player = new Player("El Pepe");
        scorecard.setPlayer(player);
        assertEquals(player, scorecard.getPlayer(), "El jugador asignado a la Scorecard debería ser el mismo que se recupera.");
    }

}
