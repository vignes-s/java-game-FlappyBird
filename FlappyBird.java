// File: FlappyBird.java
// Main class to launch the game

import javax.swing.JFrame;

public class FlappyBird {
    public static void main(String[] args) {
        // Create the game window
        JFrame frame = new JFrame("Flappy Bird");

        // Add our custom game panel
        GamePanel gamePanel = new GamePanel();
        frame.add(gamePanel);

        // Set window properties
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600); // width x height
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // center on screen
        frame.setVisible(true);
    }
}
