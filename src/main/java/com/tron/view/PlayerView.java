package com.tron.view;

import com.tron.model.Player;

import java.awt.Graphics;

public class PlayerView {

    public void draw(Graphics g, Player player) {
        g.setColor(player.getColor());
        g.fillRect(player.x - player.width / 2, player.y - player.height / 2, player.width, player.height);
        for (Shape k : player.getPath()) {
            k.draw(g);
        }
    }
}
