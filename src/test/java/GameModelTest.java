package com.tron.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameModelTest {

    private GameModel gameModel;

    @BeforeEach
    void setUp() {
        gameModel = new GameModel();
    }

    @Test
    void testAddPlayer() {
        Player player = new PlayerHuman(0, 0, 0, 0, null);
        gameModel.addPlayer(player);
        assertEquals(1, gameModel.getPlayers().size());
        assertEquals(player, gameModel.getPlayers().get(0));
    }

    @Test
    void testReset() {
        gameModel.addPlayer(new PlayerHuman(0, 0, 0, 0, null));
        gameModel.setScore(100);
        gameModel.setGameState(GameState.GAME_OVER);
        gameModel.reset();
        assertEquals(0, gameModel.getPlayers().size());
        assertEquals(0, gameModel.getScore());
        assertEquals(GameState.RUNNING, gameModel.getGameState());
    }
}