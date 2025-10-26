package com.tron.model;

import java.awt.Color;
import java.util.Random;

public abstract class TronMap {

    protected PlayerHuman player;
    protected Player[] players;
    protected Color[] colors = {Color.CYAN, Color.PINK, Color.WHITE, Color.YELLOW,
            Color.BLUE, Color.ORANGE, Color.RED, Color.GREEN};

    protected Random rand = new Random();

    protected int MAPWIDTH = 500;
    protected int MAPHEIGHT = 500;

    protected int VELOCITY = 3;

    protected int i = 0;

    protected boolean run = true;

    public TronMap(int p) {
        if (p > 8) {
            p = 8;
        }
        this.players = new Player[p];
    }

    public int[] getRandomStart() {
        int[] start = new int[4];
        int xnew = 50 + rand.nextInt(400);
        int ynew = 50 + rand.nextInt(400);
        int ra = rand.nextInt(2);
        int velx = 0;
        int vely = 0;
        if (ra == 0) {
            if (xnew < 250) {
                velx = VELOCITY;
            } else {
                velx = -VELOCITY;
            }
        } else {
            if (ynew < 250) {
                vely = VELOCITY;
            } else {
                vely = -VELOCITY;
            }
        }
        start[0] = xnew;
        start[1] = ynew;
        start[2] = velx;
        start[3] = vely;
        return start;
    }

    public int getVelocity() {
        return VELOCITY;
    }

    public Player[] getPlayers() {
        return players;
    }

    public PlayerHuman getPlayer() {
        return player;
    }

    public boolean isRunning() {
        return run;
    }

    public abstract void tick();

    public abstract void reset();

    public abstract String getScore();

    public abstract void addScore();

}
