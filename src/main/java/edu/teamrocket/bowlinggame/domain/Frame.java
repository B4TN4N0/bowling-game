package edu.teamrocket.bowlinggame.domain;

public class Frame {

    private final int frameNumber;
    private final java.util.List<Integer> rolls = new java.util.ArrayList<>();
    private static final int MAX_PINS = 10;

    public Frame(int frameNumber) {
        this.frameNumber = frameNumber;
    }

    public void addRoll(int pins) {
        rolls.add(pins);
    }

    public boolean isStrike() {
        return rolls.size() == 1 && rolls.get(0) == MAX_PINS;
    }

    public boolean isComplete() {
        return isStrike() || rolls.size() == 2;
    }

}
