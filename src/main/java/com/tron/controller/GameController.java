package com.tron.controller;

import com.tron.model.*;
import com.tron.view.MainView;
import com.tron.view.MapView;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameController {

    private MainView view;
    private GameModel model;
    private TronMap gameMode;
    private Timer timer;
    private MapView mapView;

    public GameController(MainView view) {
        this.view = view;
        this.model = new GameModel();
        this.mapView = new MapView(model);

        view.addGamePanel(createGamePanel(mapView), "game");

        addListeners();

        timer = new Timer(20, e -> tick());
    }

    private void addListeners() {
        view.getPlayButton().addActionListener(e -> view.showPanel("playMenu"));
        view.getInstructionsButton().addActionListener(e -> view.showPanel("instructionsPage"));
        view.getQuitButton().addActionListener(e -> System.exit(0));
        view.getBackButton().addActionListener(e -> view.showPanel("mainMenu"));

        view.getStoryButton().addActionListener(e -> startGame(new TronMapStory(2)));
        view.getSurvivalButton().addActionListener(e -> startGame(new TronMapSurvival(1)));
        view.getTwoPlayerButton().addActionListener(e -> startGame(new TronMapTwoPlayer(2)));

        view.getFrame().addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (gameMode != null && gameMode.getPlayer() != null && gameMode.getPlayer().getAlive()) {
                    handlePlayerKeys(e, gameMode.getPlayer(), KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT, KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_SPACE, KeyEvent.VK_B);
                }
                if (gameMode instanceof TronMapTwoPlayer) {
                    TronMapTwoPlayer twoPlayerMode = (TronMapTwoPlayer) gameMode;
                    if (twoPlayerMode.getPlayer2() != null && twoPlayerMode.getPlayer2().getAlive()) {
                        handlePlayerKeys(e, twoPlayerMode.getPlayer2(), KeyEvent.VK_A, KeyEvent.VK_D, KeyEvent.VK_W, KeyEvent.VK_S, KeyEvent.VK_Q, KeyEvent.VK_1);
                    }
                }
            }
        });
    }

    private void handlePlayerKeys(KeyEvent e, PlayerHuman player, int left, int right, int up, int down, int jump, int boost) {
        int keyCode = e.getKeyCode();
        if (keyCode == left) {
            player.setXVelocity(-gameMode.getVelocity());
            player.setYVelocity(0);
        } else if (keyCode == right) {
            player.setXVelocity(gameMode.getVelocity());
            player.setYVelocity(0);
        } else if (keyCode == up) {
            player.setYVelocity(-gameMode.getVelocity());
            player.setXVelocity(0);
        } else if (keyCode == down) {
            player.setYVelocity(gameMode.getVelocity());
            player.setXVelocity(0);
        } else if (keyCode == jump) {
            player.jump();
        } else if (keyCode == boost) {
            player.startBoost();
        }
    }

    private void startGame(TronMap gameMode) {
        this.gameMode = gameMode;
        gameMode.reset();
        model.reset();
        for (Player p : gameMode.getPlayers()) {
            model.addPlayer(p);
        }
        view.showPanel("game");
        timer.start();
        view.getFrame().setFocusable(true);
        view.getFrame().requestFocusInWindow();
    }

    private void tick() {
        if (gameMode != null && gameMode.isRunning()) {
            gameMode.tick();
            model.setPlayers(gameMode.getPlayers());
            mapView.repaint();
        } else {
            timer.stop();
        }
    }

    private JPanel createGamePanel(MapView mapView) {
        JPanel gamePanel = new JPanel(new java.awt.BorderLayout());
        gamePanel.add(mapView, java.awt.BorderLayout.CENTER);
        return gamePanel;
    }
}