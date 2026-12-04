package io.github.arkosammy12.jsweep;

import javax.swing.*;

public class Main {

    static void main() {
        SwingUtilities.invokeLater(() -> {
            try {
                MineSweeper mineSweeper = new MineSweeper();
                mineSweeper.start();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

}