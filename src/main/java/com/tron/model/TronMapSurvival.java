package com.tron.model;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TronMapSurvival extends TronMap {

    private Score highs = new Score("HighScores.txt");
    private List<Integer> highScores = new ArrayList<Integer>();

    public TronMapSurvival(int p) {
        super(p);
        this.highScores = highs.getHighScores();
    }

    @Override
    public void tick() {
        for (Player k : players) {
            if (k != null) {
                k.setBounds(MAPWIDTH, MAPHEIGHT);
                k.move();
            }
        }
        for (Player k1 : players) {
            for (Player k2 : players) {
                k1.crash(k1.intersects(k2));
            }
        }
        if (!player.getAlive()) {
            run = false;
            addScore();
        } else {
            run = true;
        }
    }

    @Override
    public String getScore() {
        return "   Score: " + ++i + "   Boost: " + player.getBoostsLeft();
    }

    @Override
    public void reset() {
        int[] start1 = getRandomStart();
        player = new PlayerHuman(start1[0], start1[1],
                start1[2], start1[3], Color.CYAN);
        players[0] = player;
        i = 0;
        run = true;
    }

    @Override
    public void addScore() {
        try {
            highs.addHighScore(i + 1);
            highScores = highs.getHighScores();
        } catch (IOException e) {
        }
    }

    public List<Integer> getHighScores() {
        return highScores;
    }
}
