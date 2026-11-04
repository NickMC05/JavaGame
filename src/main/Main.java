package main;

import javax.swing.*;

public class Main {

    public static JFrame window;

    public static void main(String[] args) {
        
        // Setup game window
        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Goofy Adventure");
        new Main().setIcon();

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        gamePanel.config.loadConfig();
        if (gamePanel.fullScreenOn)
            window.setUndecorated(true);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        // Start game
        gamePanel.setupGame();
        gamePanel.startGameThread();
    }

    public void setIcon() {

        ImageIcon icon = new ImageIcon(getClass().getResource("/player/boy_up_1.png"));
        window.setIconImage(icon.getImage());
    }
}
