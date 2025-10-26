package com.tron.model;

public class TronMapStory extends TronMap {

    private boolean win = false;
    private boolean over = false;

    public TronMapStory(int p) {
        super(p);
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
            int check = 0;
            for (Player k : players) {
                if (!k.getAlive()) {
                    check++;
                }
            }
            if (check == players.length - 1) {
                run = false;
                addScore();
            } else {
                run = true;
            }
        }
    }

    @Override
    public String getScore() {
        return "     Score: " + i + "    Level: " + (players.length - 1) + "    Boost: " + player.getBoostsLeft();
    }

    public void nextLevel() {
        win = false;
        if (players.length != 8) {
            players = new Player[players.length + 1];
            addPlayers();
        } else {
            win = true;
            over = true;
        }
    }

    public void addPlayers() {
        int[] start = getRandomStart();
        player = new PlayerHuman(
                start[0], start[1], start[2], start[3], colors[0]);
        players[0] = player;
        for (int j = 1; j < players.length; j++) {
            start = getRandomStart();
            players[j] = new PlayerAI(start[0], start[1],
                    start[2], start[3], colors[j]);
        }
        for (Player p : players) {
            p.addPlayers(players);
        }
    }

    @Override
    public void reset() {
        i = 0;
        over = false;
        win = false;
        players = new Player[2];
        addPlayers();
        run = true;
    }

    @Override
    public void addScore() {
        if (player.getAlive()) {
            i += 50 * (players.length - 1);
            win = true;
            // This timer logic needs to be moved to the controller
        } else {
            over = true;
        }
    }

    public boolean isWin() {
        return win;
    }

    public boolean isOver() {
        return over;
    }
}
