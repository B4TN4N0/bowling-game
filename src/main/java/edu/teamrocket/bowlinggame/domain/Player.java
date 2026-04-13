package edu.teamrocket.bowlinggame.domain;



public class Player {

    private String name = "";
    private final Scorecard scorecard = new Scorecard();

    public Player(String name) {
        this.name = name;
        scorecard.setPlayer(this);
    }

    public String getName() {
        return name;
    }

    public Scorecard getScorecard() {
        return scorecard;
    }
}
