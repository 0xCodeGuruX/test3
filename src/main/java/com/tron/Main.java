package com.tron;

import com.tron.controller.GameController;
import com.tron.view.MainView;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView();
            new GameController(view);
        });
    }
}
