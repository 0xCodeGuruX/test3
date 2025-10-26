package com.tron.view;

import javax.swing.*;
import java.awt.*;

public class MainView {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JButton playButton;
    private JButton instructionsButton;
    private JButton quitButton;
    private JButton storyButton;
    private JButton survivalButton;
    private JButton twoPlayerButton;
    private JButton backButton;

    public MainView() {
        frame = new JFrame("Tron");
        frame.setBackground(Color.BLACK);
        frame.setPreferredSize(new Dimension(500, 560));
        frame.setLocation(400, 100);
        frame.setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createMainMenu(), "mainMenu");
        mainPanel.add(createPlayMenu(), "playMenu");
        mainPanel.add(createInstructionsPage(), "instructionsPage");

        frame.add(mainPanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private JPanel createMainMenu() {
        JPanel mainMenu = new JPanel(new BorderLayout());
        mainMenu.setBackground(Color.BLACK);

        JComponent pict = new JComponent() {
            public void paintComponent(Graphics gc) {
                super.paintComponent(gc);
                Picture.draw(gc, "tron0_0.jpg", 0, 0);
            }
        };

        JPanel topMenu = new JPanel(new GridLayout(1, 3));
        topMenu.setBackground(Color.BLACK);

        playButton = new JButton(new ImageIcon("play_before.png"));
        playButton.setBackground(Color.BLACK);
        instructionsButton = new JButton(new ImageIcon("instructions_before.png"));
        instructionsButton.setBackground(Color.BLACK);
        quitButton = new JButton(new ImageIcon("quit_before.png"));
        quitButton.setBackground(Color.BLACK);

        topMenu.add(playButton);
        topMenu.add(instructionsButton);
        topMenu.add(quitButton);

        mainMenu.add(pict, BorderLayout.CENTER);
        mainMenu.add(topMenu, BorderLayout.SOUTH);
        return mainMenu;
    }

    private JPanel createPlayMenu() {
        JPanel playMenu = new JPanel(new BorderLayout());
        playMenu.setBackground(Color.BLACK);

        JPanel modes = new JPanel(new GridLayout(1, 3));
        modes.setBackground(Color.BLACK);

        storyButton = new JButton(new ImageIcon("story.png"));
        storyButton.setBackground(Color.BLACK);
        survivalButton = new JButton(new ImageIcon("survival.png"));
        survivalButton.setBackground(Color.BLACK);
        twoPlayerButton = new JButton(new ImageIcon("two_player.png"));
        twoPlayerButton.setBackground(Color.BLACK);

        modes.add(storyButton);
        modes.add(survivalButton);
        modes.add(twoPlayerButton);

        JPanel bottomMenu = new JPanel();
        bottomMenu.setBackground(Color.BLACK);

        backButton = new JButton(new ImageIcon("restart.png"));
        backButton.setBackground(Color.BLACK);

        bottomMenu.add(backButton);

        playMenu.add(modes, BorderLayout.CENTER);
        playMenu.add(bottomMenu, BorderLayout.SOUTH);
        return playMenu;
    }

    private JPanel createInstructionsPage() {
        JPanel instructionsPage = new JPanel(new BorderLayout());
        instructionsPage.setBackground(Color.BLACK);
        JComponent instrPict = new JComponent() {
            public void paintComponent(Graphics gc) {
                super.paintComponent(gc);
                Picture.draw(gc, "instructions_page.png", 0, 0);
            }
        };
        instructionsPage.add(instrPict, BorderLayout.CENTER);
        return instructionsPage;
    }

    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }

    public void addGamePanel(JPanel panel, String name) {
        mainPanel.add(panel, name);
    }

    public JFrame getFrame() {
        return frame;
    }

    public JButton getPlayButton() {
        return playButton;
    }

    public JButton getInstructionsButton() {
        return instructionsButton;
    }

    public JButton getQuitButton() {
        return quitButton;
    }

    public JButton getStoryButton() {
        return storyButton;
    }

    public JButton getSurvivalButton() {
        return survivalButton;
    }

    public JButton getTwoPlayerButton() {
        return twoPlayerButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}