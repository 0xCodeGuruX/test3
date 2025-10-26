package com.tron.view;

import com.tron.model.GameModel;
import com.tron.model.Player;

import javax.swing.*;
import java.awt.*;

public class MapView extends JComponent {

    private GameModel model;
    private PlayerView playerView;

    public MapView(GameModel model) {
        this.model = model;
        this.playerView = new PlayerView();
        setBackground(Color.BLACK);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        for (Player p : model.getPlayers()) {
            if (p != null) {
                playerView.draw(g, p);
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(500, 500);
    }
}