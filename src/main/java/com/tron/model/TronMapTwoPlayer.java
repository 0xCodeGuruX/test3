package com.tron.model;

import java.awt.Color;

public class TronMapTwoPlayer extends TronMap {

    private PlayerHuman player2;

    private int i = 0;
    private int j = 0;

    private boolean p1 = false;
    private boolean p2 = false;
    private boolean tie = false;

    public TronMapTwoPlayer(int p) {
        super(p);
    }

    @Override
    public void tick() {
        player.setBounds(MAPWIDTH, MAPHEIGHT);
        player.move();
        player2.setBounds(MAPWIDTH, MAPHEIGHT);
        player2.move();
        for (Player k1 : players) {
            for (Player k2 : players) {
                k1.crash(k1.intersects(k2));
            }
        }
        if (!player.getAlive() || !player2.getAlive()) {
            run = false;
            addScore();
        }
    }

    public void restartGame() {
        i = 0;
        j = 0;
    }

    @Override
    public String getScore() {
        return "   Player 1: " + i + "    Boost: " + player.getBoostsLeft() + "   Player 2: " + j + "    Boost: " + player2.getBoostsLeft();
    }

    @Override
    public void reset() {
        p1 = false;
        p2 = false;
        tie = false;
        int[] start1 = getRandomStart();
        player = new PlayerHuman(
                start1[0], start1[1], start1[2], start1[3], Color.CYAN);
        players[0] = player;
        int[] start2 = getRandomStart();
        player2 = new PlayerHuman(
                start2[0], start2[1], start2[2], start2[3], Color.PINK);
        players[1] = player2;
        run = true;
    }

    @Override
    public void addScore() {
        if (!run) {
            if (player2.getAlive()) {
                p2 = true;
                j++;
            } else if (player.getAlive()) {
                p1 = true;
                i++;
            } else {
                tie = true;
            }
        }
    }

    public boolean isP1Wins() {
        return p1;
    }

    public boolean isP2Wins() {
        return p2;
    }

    public boolean isTie() {
        return tie;
    }

    public PlayerHuman getPlayer2() {
        return player2;
    }
}
