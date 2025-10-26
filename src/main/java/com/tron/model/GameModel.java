package com.tron.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameModel {

    private List<Player> players;
    private GameState gameState;
    private int score;

    public GameModel() {
        this.players = new ArrayList<>();
        this.gameState = GameState.RUNNING;
        this.score = 0;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player player) {
        this.players.add(player);
    }

    public void setPlayers(Player[] players) {
        this.players = new ArrayList<>(Arrays.asList(players));
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void incrementScore(int amount) {
        this.score += amount;
    }

    public void reset() {
        players.clear();
        gameState = GameState.RUNNING;
        score = 0;
    }
}