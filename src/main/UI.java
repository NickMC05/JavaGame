package main;

import entity.Entity;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class UI {

    GamePanel gamePanel;
    Graphics2D graphics2D;
    Font arial_40, arial_80Bold;
    BufferedImage heart_full, heart_half, heart_blank, crystal_full, crystal_blank;
    ArrayList<String> message = new ArrayList<>();
    ArrayList<Integer> messageCounter = new ArrayList<>();
    public String currentDialogue = "";
    public int commandNumber = 0;
    public int slotColumn = 0;
    public int slotRow = 0;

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
        Entity heart = new OBJECT_Heart(gamePanel);
        heart_full = heart.image;
        heart_half = heart.image2;
        heart_blank = heart.image3;
        Entity crystal = new OBJECT_ManaCrystal(gamePanel);
        crystal_full = crystal.image;
        crystal_blank = crystal.image2;
    }

    public void addMessage(String text) {

        message.add(text);
        messageCounter.add(0);
    }

    public void draw(Graphics2D graphics2D) {

        this.graphics2D = graphics2D;
        graphics2D.setFont(arial_40);
        graphics2D.setColor(Color.white);

        switch (gamePanel.gameState) {

            case title -> drawTitleScreen();
            case play -> {
                drawPlayerLife();
                drawMessage();
            }
            case pause -> drawPauseScreen();
            case dialogue -> drawDialogueScreen();
            case character -> {
                drawCharacterScreen();
                drawInventory();
            }
        }
    }

    private void drawPlayerLife() {

        int x = gamePanel.tileSize / 2;
        int y = gamePanel.tileSize / 2;
        int i = 0;

        // Draw blank life
        while (i < gamePanel.player.maxLife/2) {
            graphics2D.drawImage(heart_blank, x, y, null);
            i++;
            x += gamePanel.tileSize;
        }

        // Draw current life
        x = gamePanel.tileSize / 2;
        y = gamePanel.tileSize / 2;
        i = 0;
        while (i < gamePanel.player.life) {
            graphics2D.drawImage(heart_half, x, y, null);
            i++;
            if (i < gamePanel.player.life)
                graphics2D.drawImage(heart_full, x, y, null);
            i++;
            x += gamePanel.tileSize;
        }

        // Draw blank mana
        x = (gamePanel.tileSize / 2) - 5;
        y = (int) (gamePanel.tileSize * 1.5);
        i = 0;
        while (i < gamePanel.player.maxMana) {
            graphics2D.drawImage(crystal_blank, x, y, null);
            i++;
            x += 35;
        }

        // Draw mana
        x = (gamePanel.tileSize / 2) - 5;
        y = (int) (gamePanel.tileSize * 1.5);
        i = 0;
        while (i < gamePanel.player.mana) {
            graphics2D.drawImage(crystal_full, x, y, null);
            i++;
            x += 35;
        }
    }

    public void drawMessage() {

        int messageX = gamePanel.tileSize;
        int messageY = gamePanel.tileSize * 4;
        graphics2D.setFont(graphics2D.getFont().deriveFont(Font.BOLD, 32F));

        for (int i = 0; i < message.size(); i++) {

            if (message.get(i) != null) {

                graphics2D.setColor(Color.black);
                graphics2D.drawString(message.get(i), messageX+2, messageY+2);
                graphics2D.setColor(Color.white);
                graphics2D.drawString(message.get(i), messageX, messageY);

                messageCounter.set(i, messageCounter.get(i) + 1);
                messageY += 50;

                if (messageCounter.get(i) > 180) {

                    message.remove(i);
                    messageCounter.remove(i);
                }
            }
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

    private void drawCharacterScreen() {

        // TODO: make it less hardcoded for maintainability

        // Create a frame
        final int frameX = gamePanel.tileSize * 2;
        final int frameY = gamePanel.tileSize;
        final int frameWidth = gamePanel.tileSize * 5;
        final int frameHeight = gamePanel.tileSize * 10;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // Text
        graphics2D.setColor(Color.white);
        graphics2D.setFont(graphics2D.getFont().deriveFont(32F));

        int textX = frameX + 20;
        int textY = frameY + gamePanel.tileSize;
        final int lineHeight = 35;

        // Names
        graphics2D.drawString("Level", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Life", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Mana", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Strength", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Dexterity", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Attack", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Defense", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Exp", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Next Level", textX, textY);
        textY += lineHeight;
        graphics2D.drawString("Coin", textX, textY);
        textY += lineHeight + 10;
        graphics2D.drawString("Weapon", textX, textY);
        textY += lineHeight + 15;
        graphics2D.drawString("Shield", textX, textY);

        // Values
        int tailX = (frameX + frameWidth) - 30;
        textY = frameY + gamePanel.tileSize;
        String value;

        value = String.valueOf(gamePanel.player.level);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.life + "/" + gamePanel.player.maxLife);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.mana + "/" + gamePanel.player.maxMana);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.strength);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.dexterity);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.attack);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.defense);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.exp);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.nextLevelExp);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.coin);
        textX = getXforAlignToRightText(value, tailX);
        graphics2D.drawString(value, textX, textY);
        textY += lineHeight;

        graphics2D.drawImage(gamePanel.player.currentWeapon.down1, tailX-gamePanel.tileSize, textY-24, null);
        textY += gamePanel.tileSize;

        graphics2D.drawImage(gamePanel.player.currentShield.down1, tailX-gamePanel.tileSize, textY-24, null);
    }

    private void drawInventory() {

        // Frame
        int frameX = gamePanel.tileSize * 9;
        int frameY = gamePanel.tileSize;
        int frameWidth = gamePanel.tileSize * 6;
        int frameHeight = gamePanel.tileSize * 5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // Slot
        final int slotXstart = frameX + 20;
        final int slotYstart = frameY + 20;
        int slotX = slotXstart;
        int slotY = slotYstart;
        int slotSize = gamePanel.tileSize + 3;

        // Draw player's items
        for (int i = 0; i < gamePanel.player.inventory.size(); i++) {

            // Equip cursor
            if (gamePanel.player.inventory.get(i) == gamePanel.player.currentWeapon ||
                gamePanel.player.inventory.get(i) == gamePanel.player.currentShield) {

                graphics2D.setColor(new Color(240, 190, 90));
                graphics2D.fillRoundRect(slotX, slotY, gamePanel.tileSize, gamePanel.tileSize, 10, 10);
            }

            graphics2D.drawImage(gamePanel.player.inventory.get(i).down1, slotX, slotY, null);

            slotX += slotSize;

            if (i == 4 || i == 9 || i == 14) {

                slotX = slotXstart;
                slotY += slotSize;
            }
        }

        // Cursor
        int cursorX = slotXstart + (slotSize * slotColumn);
        int cursorY = slotYstart + (slotSize * slotRow);
        int cursorWidth = gamePanel.tileSize;
        int cursorHeight = gamePanel.tileSize;

        // Draw cursor
        graphics2D.setColor(Color.white);
        graphics2D.setStroke(new BasicStroke(3));
        graphics2D.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);

        // Description frame
        int descriptionFrameX = frameX;
        int descriptionFrameY = frameY + frameHeight;
        int descriptionFrameWidth = frameWidth;
        int descriptionFrameHeight = gamePanel.tileSize * 3;

        // Draw description
        int textX = descriptionFrameX + 20;
        int textY = descriptionFrameY + gamePanel.tileSize;
        graphics2D.setFont(graphics2D.getFont().deriveFont(28F));

        int itemIndex = getItemIndexOnSlot();
        if (itemIndex< gamePanel.player.inventory.size()) {

            drawSubWindow(descriptionFrameX, descriptionFrameY, descriptionFrameWidth, descriptionFrameHeight);

            for (String line: gamePanel.player.inventory.get(itemIndex).description.split("\n")) {
                graphics2D.drawString(line, textX, textY);
                textY += 32;
            }
        }
    }

    public int getItemIndexOnSlot() { return slotColumn + (slotRow * 5); }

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

    private int getXforAlignToRightText(String text, int tailX) {

        int length = (int) graphics2D.getFontMetrics().getStringBounds(text, graphics2D).getWidth();
        int x = tailX - length;
        return x;
    }
}
