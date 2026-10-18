package main;

import object.OBJECT_Key;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

public class UI {

    GamePanel gamePanel;
    Font arial_40, arial_80Bold;
    BufferedImage keyImage;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;

    double playTime;
    DecimalFormat decimalFormat = new DecimalFormat("#0.00");

    public UI(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        arial_40 = new Font("Arial", Font.PLAIN, 40);
        arial_80Bold = new Font("Arial", Font.BOLD, 80);

        OBJECT_Key key = new OBJECT_Key(gamePanel);
        keyImage = key.image;
    }

    public void showMessage(String text) {

        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D graphics2D) {

        // Game completed UI
        if (gameFinished) {

            // Subtext
            graphics2D.setFont(arial_40);
            graphics2D.setColor(Color.white);

            String text;
            int textLength;
            int x, y;

            text = "You found the treasure!";
            textLength = (int) graphics2D.getFontMetrics().getStringBounds(text, graphics2D).getWidth();
            x = (gamePanel.screenWidth / 2) - (textLength / 2);
            y = (gamePanel.screenHeight / 2) - (gamePanel.tileSize * 3);
            graphics2D.drawString(text, x, y);

            // Time
            text = "Your time is: " + decimalFormat.format(playTime) + "!";
            textLength = (int) graphics2D.getFontMetrics().getStringBounds(text, graphics2D).getWidth();
            x = (gamePanel.screenWidth / 2) - (textLength / 2);
            y = (gamePanel.screenHeight / 2) + (gamePanel.tileSize * 4);
            graphics2D.drawString(text, x, y);

            // Title
            graphics2D.setFont(arial_80Bold);
            graphics2D.setColor(Color.yellow);

            text = "Congratulations!";
            textLength = (int) graphics2D.getFontMetrics().getStringBounds(text, graphics2D).getWidth();
            x = (gamePanel.screenWidth / 2) - (textLength / 2);
            y = (gamePanel.screenHeight / 2) + (gamePanel.tileSize * 2);
            graphics2D.drawString(text, x, y);

            gamePanel.gameThread = null;
        }
        else {

            graphics2D.setFont(arial_40);
            graphics2D.setColor(Color.white);
            graphics2D.drawImage(keyImage, gamePanel.tileSize / 2, gamePanel.tileSize / 2, gamePanel.tileSize, gamePanel.tileSize, null);
            graphics2D.drawString("x " + gamePanel.player.hasKey, 75, 65);

            // Time
            playTime += (double) 1 / 60;
            graphics2D.drawString("Time: " + decimalFormat.format(playTime), gamePanel.tileSize * 11, 65);

            // If notification message is on
            if (messageOn) {

                graphics2D.setFont(graphics2D.getFont().deriveFont(30F));
                graphics2D.drawString(message, gamePanel.tileSize / 2, gamePanel.tileSize * 5);

                messageCounter++;

                if (messageCounter > 120) {

                    messageCounter = 0;
                    messageOn = false;
                }
            }
        }
    }
}
