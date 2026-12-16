package app;

import gui.MainGUI;

import javax.swing.*;

public class FullDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}