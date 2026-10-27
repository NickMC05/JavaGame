package main;

import object.OBJECT_Heart;
import object.OBJECT_Key;
import object.SuperObject;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

public class UI {

    GamePanel gamePanel;
    Graphics2D graphics2D;
    Font arial_40, arial_80Bold;
    BufferedImage heart_full, heart_half, heart_blank;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialogue = "";
    public int commandNumber = 0;

    enum TitleScreenState {
        first,
        second
    }
    public TitleScreenState titleScreenState = TitleScreenState.first;

    public UI(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        arial_40 = new Font("Arial", Font.PLAIN, 40);
        arial_80Bold = new Font("Arial", Font.BOLD, 80);

        // Create HUD object
        SuperObject heart = new OBJECT_Heart(gamePanel);
        heart_full = heart.image;
        heart_half = heart.image2;
        heart_blank = heart.image3;
    }

    public void showMessage(String text) {

        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D graphics2D) {

        this.graphics2D = graphics2D;
        graphics2D.setFont(arial_40);
        graphics2D.setColor(Color.white);

        switch (gamePanel.gameState) {

            case title -> drawTitleScreen();
            case play -> drawPlayerLife();
            case pause -> drawPauseScreen();
            case dialogue -> drawDialogueScreen();
        }
    }

    private void drawPlayerLife() {

        // Test
        gamePanel.player.life = 3;

        int x = gamePanel.tileSize / 2;
        int y = gamePanel.tileSize / 2;
        int i = 0;

        // Draw blank life
        while (i < gamePanel.player.maxLife/2) {

            graphics2D.drawImage(heart_blank, x, y, null);
            i++;
            x += gamePanel.tileSize;
        }

        // Reset
        x = gamePanel.tileSize / 2;
        y = gamePanel.tileSize / 2;
        i = 0;

        // Draw current life
        while (i < gamePanel.player.life) {

            graphics2D.drawImage(heart_half, x, y, null);
            i++;
            if (i < gamePanel.player.life)
                graphics2D.drawImage(heart_full, x, y, null);
            i++;
            x += gamePanel.tileSize;
        }

    }

    private void drawTitleScreen() {

        // First title screen
        if (titleScreenState == TitleScreenState.first) {

            // Background color
            graphics2D.setColor(new Color(70, 120, 80));
            graphics2D.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);

            // Title name
            graphics2D.setFont(graphics2D.getFont().deriveFont(Font.BOLD, 96F));
            String text = "Goofy Adventure";
            int x = getXforCenteredText(text);
            int y = gamePanel.tileSize * 3;

            // Shadow
            graphics2D.setColor(Color.gray);
            graphics2D.drawString(text, x + 5, y + 5);

            // Main color
            graphics2D.setColor(Color.white);
            graphics2D.drawString(text, x, y);

            // Player character image
            x = (gamePanel.screenWidth / 2) - gamePanel.tileSize;
            y += gamePanel.tileSize * 2;
            graphics2D.drawImage(gamePanel.player.down1, x, y, gamePanel.tileSize * 2, gamePanel.tileSize * 2, null);

            // Menu
            graphics2D.setFont(graphics2D.getFont().deriveFont(Font.BOLD, 48F));

            text = "New Game";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize * 4;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 0)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);

            text = "Load Game";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 1)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);

            text = "Quit";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 2)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);
        }

        // Second title screen
        else if (titleScreenState == TitleScreenState.second) {

            // Class selection screen
            graphics2D.setColor(Color.white);
            graphics2D.setFont(graphics2D.getFont().deriveFont(Font.BOLD, 42F));

            String text = "Select your class!";
            int x = getXforCenteredText(text);
            int y = gamePanel.tileSize * 3;
            graphics2D.drawString(text, x, y);

            text = "Fighter";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize * 3;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 0)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);

            text = "Thief";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 1)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);

            text = "Sorcerer";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 2)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);

            text = "Back";
            x = getXforCenteredText(text);
            y += gamePanel.tileSize * 2;
            graphics2D.drawString(text, x, y);
            if (commandNumber == 3)
                graphics2D.drawString(">", x - gamePanel.tileSize, y);
        }
    }

    private void drawPauseScreen() {

        graphics2D.setFont(graphics2D.getFont().deriveFont(Font.PLAIN, 80F));

        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gamePanel.screenHeight / 2;

        graphics2D.drawString(text, x, y);
    }

    private void drawDialogueScreen() {

        // Window
        int x = gamePanel.tileSize * 2;
        int y = gamePanel.tileSize / 2;
        int width = gamePanel.screenWidth - (gamePanel.tileSize * 4);
        int height = gamePanel.tileSize * 4;
        drawSubWindow(x, y, width, height);

        // Text
        graphics2D.setFont(graphics2D.getFont().deriveFont(Font.PLAIN, 20F));
        x += gamePanel.tileSize;
        y += gamePanel.tileSize;
        for (String line : currentDialogue.split("\n")) {
            graphics2D.drawString(line, x, y);
            y += 40;
        }
    }

    private void drawSubWindow(int x, int y, int width, int height) {

        graphics2D.setColor(new Color(0, 0, 0, 200));
        graphics2D.fillRoundRect(x, y, width, height, 35, 35);

        graphics2D.setColor(Color.white);
        graphics2D.setStroke(new BasicStroke(5));
        graphics2D.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
    }

    private int getXforCenteredText(String text) {

        int length = (int) graphics2D.getFontMetrics().getStringBounds(text, graphics2D).getWidth();
        int x = (gamePanel.screenWidth / 2) - (length / 2);
        return x;
    }
}
