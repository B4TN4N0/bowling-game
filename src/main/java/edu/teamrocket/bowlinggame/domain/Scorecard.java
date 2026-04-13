package edu.teamrocket.bowlinggame.domain;

public class Scorecard {
    private Player player;
    private Frame[] frames;
    private Byte score;
    private Byte rollIndex;

    public Scorecard() {
        frames = new Frame[10];
        score = 0;
        rollIndex = 0;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public Frame[] getFrames() {
        return frames;
    }

    public Byte getScore() {
        return score;
    }

    public void addFrame(Frame frame) {
        if (rollIndex < frames.length) {
            frames[rollIndex] = frame;
            rollIndex++;
        }
    }

    public int calculateTotalScore() {
        int totalScore = 0;
        for (Frame frame : frames) {
            if (frame != null) {
                totalScore += frame.getBaseScore();
            }
        }
        return totalScore;
    }
}
