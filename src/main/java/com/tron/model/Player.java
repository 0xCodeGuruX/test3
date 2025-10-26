package com.tron.model;

import com.tron.view.Shape;

import java.awt.Color;
import java.util.ArrayList;

public abstract class Player extends GameObject {

    private Color color;

    boolean alive = true;
    boolean jump = false;
    boolean booster = false;

    int startVel = 0;
    int boostLeft = 3;

    public static int WIDTH = 5;
    public static int HEIGHT = 5;
    static int VELBOOST = 5;
    static int JUMPHEIGHT = 16;

    ArrayList<Shape> lines = new ArrayList<Shape>();

    public Player(int randX, int randY, int velx, int vely, Color color) {
        super(randX, randY, velx, vely, WIDTH, HEIGHT);
        startVel = Math.max(Math.abs(velx), Math.abs(vely));
        this.color = color;
    }

    public int getBoostsLeft() {
        return boostLeft;
    }

    public void accelerate() {
        if (x < 0 || x > rightBound) {
            velocityX = 0;
            alive = false;
        }
        if (y < 0 || y > bottomBound) {
            velocityY = 0;
            alive = false;
        }
    }

    public void jump() {
        jump = true;
    }

    public void startBoost() {
        if (boostLeft > 0) {
            booster = true;
            boostLeft--;
        }
    }

    public void stopBoost() {
        booster = false;
    }

    public void boost() {
        if (booster) {
            if (velocityX > 0) {
                velocityX = VELBOOST;
            } else if (velocityX < 0) {
                velocityX = -VELBOOST;
            } else if (velocityY > 0) {
                velocityY = VELBOOST;
            } else if (velocityY < 0) {
                velocityY = -VELBOOST;
            }
        } else {
            if (velocityX > 0) {
                velocityX = startVel;
            } else if (velocityX < 0) {
                velocityX = -startVel;
            } else if (velocityY > 0) {
                velocityY = startVel;
            } else if (velocityY < 0) {
                velocityY = -startVel;
            }
        }
    }

    public boolean getAlive() {
        return alive;
    }

    public ArrayList<Shape> getPath() {
        return lines;
    }

    public void crash(Intersection i) {
        if (i == Intersection.UP) {
            velocityX = 0;
            velocityY = 0;
            alive = false;
        }
    }

    public Color getColor() {
        return color;
    }

    public abstract void move();

    abstract void addPlayers(Player[] players);

}
