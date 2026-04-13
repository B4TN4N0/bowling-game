package edu.teamrocket.bowlinggame.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FrameTest {

    @Test
    void testFrameCompletion() {
        Frame frame = new Frame(1);
        frame.addRoll(4);
        assertFalse(frame.isComplete(), "El cuadro no debería estar completo con un solo tiro (si no es strike).");

        frame.addRoll(5);
        assertTrue(frame.isComplete(), "El cuadro debería estar completo tras dos tiros.");
    }

    @Test
    void testStrikeIsComplete() {
        Frame frame = new Frame(1);
        frame.addRoll(10);
        assertTrue(frame.isComplete(), "Un strike debería completar el cuadro inmediatamente.");
    }
}
