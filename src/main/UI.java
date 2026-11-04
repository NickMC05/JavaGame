package main;

import entity.Entity;
import environment.Lighting;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class UI {

    GamePanel gamePanel;
    Graphics2D graphics2D;
    Font arial_40, arial_80Bold;
    BufferedImage heart_full, heart_half, heart_blank, crystal_full, crystal_blank, coin;
    ArrayList<String> message = new ArrayList<>();
    ArrayList<Integer> messageCounter = new ArrayList<>();
    public String currentDialogue = "";
    public int commandNumber = 0;
    public int playerSlotColumn = 0;
    public int playerSlotRow = 0;
    public int npcSlotColumn = 0;
    public int npcSlotRow = 0;
    int subState = 0;
    int counter = 0;
    public Entity npc;
    int charIndex = 0;
    String combinedText = "";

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
        Entity bronzeCoin = new OBJECT_Coin_Bronze(gamePanel);
        coin = bronzeCoin.down1;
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
                drawMonsterLife();
                drawMessage();
            }
            case pause -> drawPauseScreen();
            case dialogue -> drawDialogueScreen();
            case character -> {
                drawCharacterScreen();
                drawInventory(gamePanel.player, true);
            }
            case options -> drawOptionsScreen();
            case gameOver -> drawGameOverScreen();
            case transition -> drawTransition();
            case trade -> drawTradeScreen();
            case sleep -> drawSleepScreen();
        }
    }

    private void drawPlayerLife() {

        int x = gamePanel.tileSize / 2;
        int y = gamePanel.tileSize / 2;
        int i = 0;
        int iconSize = 32;
        int manaStartX = (gamePanel.tileSize / 2) - 5;
        int manaStartY = 0;

        // Draw blank life
        while (i < gamePanel.player.maxLife / 2) {
            graphics2D.drawImage(heart_blank, x, y, iconSize, iconSize, null);
            i++;
            x += iconSize;
            manaStartY = y + 32;
            if (i % 8 == 0) {
                x = gamePanel.tileSize / 2;
                y += iconSize;
            }
        }

        // Draw current life
        x = gamePanel.tileSize / 2;
        y = gamePanel.tileSize / 2;
        i = 0;
        while (i < gamePanel.player.life) {
            graphics2D.drawImage(heart_half, x, y, iconSize, iconSize, null);
            i++;
            if (i < gamePanel.player.life)
                graphics2D.drawImage(heart_full, x, y, iconSize, iconSize, null);
            i++;
            x += iconSize;
            if (i % 16 == 0) {
                x = gamePanel.tileSize / 2;
                y += iconSize;
            }
        }

        // Draw blank mana
        x = manaStartX;
        y = manaStartY;
        i = 0;
        while (i < gamePanel.player.maxMana) {
            graphics2D.drawImage(crystal_blank, x, y, iconSize, iconSize, null);
            i++;
            x += 20;
            if (i % 10 == 0) {
                x = manaStartX;
                y += iconSize;
            }
        }

        // Draw mana
        x = manaStartX;
        y = manaStartY;
        i = 0;
        while (i < gamePanel.player.mana) {
            graphics2D.drawImage(crystal_full, x, y, iconSize, iconSize, null);
            i++;
            x += 20;
            if (i % 10 == 0) {
                x = manaStartX;
                y += iconSize;
            }
        }
    }

    public void drawMonsterLife() {

        for (int i = 0; i < gamePanel.monster[1].length; i++) {

            Entity monster = gamePanel.monster[gamePanel.currentMap][i];

            if (monster != null && monster.inCamera()) {

                if (monster.hpBarOn && !monster.boss) {

                    double oneScale = (double) gamePanel.tileSize / monster.maxLife;
                    double hpBarValue = oneScale * monster.life;

                    graphics2D.setColor(new Color(0, 0, 0));
                    graphics2D.fillRect(monster.getScreenX() - 1, monster.getScreenY() - 16, gamePanel.tileSize + 2, 12);

                    graphics2D.setColor(new Color(255, 0, 0));
                    graphics2D.fillRect(monster.getScreenX(), monster.getScreenY() - 15, (int) hpBarValue, 10);

                    monster.hpBarCounter++;

                    if (monster.hpBarCounter > 600) {

                        monster.hpBarCounter = 0;
                        monster.hpBarOn = false;
                    }
                }
                else if (monster.boss) {

                    double oneScale = (double) gamePanel.tileSize * 8 / monster.maxLife;
                    double hpBarValue = oneScale * monster.life;

                    int x = gamePanel.screenWidth / 2 - gamePanel.tileSize * 4;
                    int y = gamePanel.tileSize * 10;

                    graphics2D.setColor(new Color(0, 0, 0));
                    graphics2D.fillRect(x - 1, y - 1, gamePanel.tileSize * 8 + 2, 22);

                    graphics2D.setColor(new Color(255, 0, 0));
                    graphics2D.fillRect(x, y, (int) hpBarValue, 20);

                    graphics2D.setFont(graphics2D.getFont().deriveFont(Font.BOLD, 24f));
                    graphics2D.setColor(Color.white);
                    graphics2D.drawString(monster.name, x + 4, y - 10);
                }
            }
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

    private void drawPauseScreen() {

        graphics2D.setFont(graphics2D.getFont().deriveFont(Font.PLAIN, 80F));

        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gamePanel.screenHeight / 2;

        graphics2D.drawString(text, x, y);
    }

    public void drawDialogueScreen() {

        // Window
        int x = gamePanel.tileSize * 3;
        int y = gamePanel.tileSize / 2;
        int width = gamePanel.screenWidth - (gamePanel.tileSize * 4);
        int height = gamePanel.tileSize * 4;
        drawSubWindow(x, y, width, height);

        // Text
        graphics2D.setFont(graphics2D.getFont().deriveFont(Font.PLAIN, 20F));
        x += gamePanel.tileSize;
        y += gamePanel.tileSize;

        if (npc.dialogues[npc.dialogueSet][npc.dialogueIndex] != null) {

            // Instant show the whole dialogue text
                // currentDialogue = npc.dialogues[npc.dialogueSet][npc.dialogueIndex];

            char characters[] = npc.dialogues[npc.dialogueSet][npc.dialogueIndex].toCharArray();

            if (charIndex < characters.length) {

                gamePanel.playSoundEffect(17);
                String string = String.valueOf(characters[charIndex]);
                combinedText = combinedText + string;
                currentDialogue = combinedText;

                charIndex++;
            }

            if (gamePanel.keyHandler.enterPressed) {

                charIndex = 0;
                combinedText = "";

                if (gamePanel.gameState == GamePanel.GameState.dialogue || gamePanel.gameState == GamePanel.GameState.cutscene) {

                    npc.dialogueIndex++;
                    gamePanel.keyHandler.enterPressed = false;
                }
            }
        } else {

            npc.dialogueIndex = 0;

            if (gamePanel.gameState == GamePanel.GameState.dialogue)
                gamePanel.gameState = GamePanel.GameState.play;

            else if (gamePanel.gameState == GamePanel.GameState.cutscene)
                gamePanel.cutsceneManager.scenePhase++;
        }

        for (String line : currentDialogue.split("\n")) {

            graphics2D.drawString(line, x, y);
            y += 40;
        }
    }

    private void drawCharacterScreen() {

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

    private void drawInventory(Entity entity, boolean cursor) {

        int frameX = 0;
        int frameY = 0;
        int frameWidth = 0;
        int frameHeight = 0;
        int slotColumn = 0;
        int slotRow = 0;

        if (entity == gamePanel.player) {

            frameX = gamePanel.tileSize * 12;
            frameY = gamePanel.tileSize;
            frameWidth = gamePanel.tileSize * 6;
            frameHeight = gamePanel.tileSize * 5;
            slotColumn = playerSlotColumn;
            slotRow = playerSlotRow;
        }
        else {

            frameX = gamePanel.tileSize * 2;
            frameY = gamePanel.tileSize;
            frameWidth = gamePanel.tileSize * 6;
            frameHeight = gamePanel.tileSize * 5;
            slotColumn = npcSlotColumn;
            slotRow = npcSlotRow;
        }

        // Frame
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // Slot
        final int slotXstart = frameX + 20;
        final int slotYstart = frameY + 20;
        int slotX = slotXstart;
        int slotY = slotYstart;
        int slotSize = gamePanel.tileSize + 3;

        // Draw player's items
        for (int i = 0; i < entity.inventory.size(); i++) {

            // Equip cursor
            if (entity.inventory.get(i) == entity.currentWeapon ||
                    entity.inventory.get(i) == entity.currentShield ||
                    entity.inventory.get(i) == entity.currentLight) {

                graphics2D.setColor(new Color(240, 190, 90));
                graphics2D.fillRoundRect(slotX, slotY, gamePanel.tileSize, gamePanel.tileSize, 10, 10);
            }

            graphics2D.drawImage(entity.inventory.get(i).down1, slotX, slotY, null);

            // Display amount
            if (entity == gamePanel.player && entity.inventory.get(i).amount > 1) {

                graphics2D.setFont(graphics2D.getFont().deriveFont(32F));
                int amountX;
                int amountY;

                String string = Integer.toString(entity.inventory.get(i).amount);
                amountX = getXforAlignToRightText(string, slotX + 44);
                amountY = slotY + gamePanel.tileSize;

                // Shadow
                graphics2D.setColor(new Color(60, 60, 60));
                graphics2D.drawString(string, amountX, amountY);

                // Number
                graphics2D.setColor(Color.white);
                graphics2D.drawString(string, amountX-3, amountY-3);
            }

            slotX += slotSize;

            if (i == 4 || i == 9 || i == 14) {

                slotX = slotXstart;
                slotY += slotSize;
            }
        }

        // Cursor
        if (cursor) {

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

            int itemIndex = getItemIndexOnSlot(slotColumn, slotRow);
            if (itemIndex < entity.inventory.size()) {

                drawSubWindow(descriptionFrameX, descriptionFrameY, descriptionFrameWidth, descriptionFrameHeight);

                for (String line : entity.inventory.get(itemIndex).description.split("\n")) {
                    graphics2D.drawString(line, textX, textY);
                    textY += 32;
                }
            }
        }
    }

    private void drawOptionsScreen() {

        graphics2D.setColor(Color.white);
        graphics2D.setFont(graphics2D.getFont().deriveFont(32F));

        // Sub window
        int frameX = gamePanel.tileSize * 6;
        int frameY =  gamePanel.tileSize;
        int frameWidth = gamePanel.tileSize * 8;
        int frameHeight = gamePanel.tileSize * 10;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        switch (subState) {
            case 0 -> options_top(frameX, frameY);
            case 1 -> options_fullScreenNotification(frameX, frameY);
            case 2 -> options_control(frameX, frameY);
            case 3 -> options_endGameConfirmation(frameX, frameY);
        }

        gamePanel.keyHandler.enterPressed = false;
    }

    private void options_top(int frameX, int frameY) {

        int textX;
        int textY;

        // Title
        String text = "Options";
        textX = getXforCenteredText(text);
        textY = frameY + gamePanel.tileSize;
        graphics2D.drawString(text, textX, textY);

        // Full screen on/off
        textX = frameX + gamePanel.tileSize;
        textY += gamePanel.tileSize * 2;
        graphics2D.drawString("Full Screen", textX, textY);
        if (commandNumber == 0) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                gamePanel.fullScreenOn = !gamePanel.fullScreenOn;
                subState = 1;
            }
        }

        // Music
        textY += gamePanel.tileSize;
        graphics2D.drawString("Music", textX, textY);
        if (commandNumber == 1)
            graphics2D.drawString(">", textX-25, textY);

        // Sound Effect
        textY += gamePanel.tileSize;
        graphics2D.drawString("SFX", textX, textY);
        if (commandNumber == 2)
            graphics2D.drawString(">", textX-25, textY);

        // Control
        textY += gamePanel.tileSize;
        graphics2D.drawString("Control", textX, textY);
        if (commandNumber == 3) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                subState = 2;
            }
        }

        // End Game
        textY += gamePanel.tileSize;
        graphics2D.drawString("End Game", textX, textY);
        if (commandNumber == 4) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                subState = 3;
                commandNumber = 0;
            }
        }

        // Back
        textY += gamePanel.tileSize * 2;
        graphics2D.drawString("Back", textX, textY);
        if (commandNumber == 5) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                gamePanel.gameState = GamePanel.GameState.play;
                commandNumber = 0;
            }
        }

        // Full screen check box
        textX = frameX + (int) (gamePanel.tileSize * 4.5);
        textY = frameY + gamePanel.tileSize * 2 + 24;
        graphics2D.setStroke(new BasicStroke(3));
        graphics2D.drawRect(textX, textY, 24, 24);
        if (gamePanel.fullScreenOn)
            graphics2D.fillRect(textX, textY, 24, 24);

        // Music volume
        textY += gamePanel.tileSize;
        graphics2D.drawRect(textX, textY, 120, 24);
        int volumeWidth = 24 * gamePanel.music.volumeScale;
        graphics2D.fillRect(textX, textY, volumeWidth, 24);

        // Sound effect volume
        textY += gamePanel.tileSize;
        graphics2D.drawRect(textX, textY, 120, 24);
        volumeWidth = 24 * gamePanel.soundEffect.volumeScale;
        graphics2D.fillRect(textX, textY, volumeWidth, 24);

        gamePanel.config.saveConfig();
    }

    private void options_fullScreenNotification(int frameX, int frameY) {

        int textX = frameX + gamePanel.tileSize;
        int textY = frameY + gamePanel.tileSize * 3;

        currentDialogue = "The change will take\neffect after restarting\nthe game.";

        for (String line: currentDialogue.split("\n")) {
            graphics2D.drawString(line, textX, textY);
            textY += 40;
        }

        // Back
        textY = frameY + gamePanel.tileSize * 9;
        graphics2D.drawString("Back", textX, textY);
        if (commandNumber == 0) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed)
                subState = 0;
        }
    }

    private void options_control(int frameX, int frameY) {

        int textX;
        int textY;

        // Title
        String text = "Control";
        textX = getXforCenteredText(text);
        textY = frameY + gamePanel.tileSize;
        graphics2D.drawString(text, textX, textY);

        textX = frameX + gamePanel.tileSize;
        textY += gamePanel.tileSize;

        graphics2D.drawString("Move", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("Confirm/Attack", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("Shoot/Cast", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("Character Screen", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("Pause", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("Options", textX, textY);

        textX = frameX + gamePanel.tileSize * 6;
        textY = frameY + gamePanel.tileSize * 2;
        graphics2D.drawString("WASD", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("ENTER", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("F", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("C", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("P", textX, textY);
        textY += gamePanel.tileSize;
        graphics2D.drawString("ESC", textX, textY);

        // Back
        textX = frameX + gamePanel.tileSize;
        textY = frameY + gamePanel.tileSize * 9;
        graphics2D.drawString("Back", textX, textY);
        if (commandNumber == 0) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                subState = 0;
                commandNumber = 3;
            }
        }
    }

    private void options_endGameConfirmation(int frameX, int frameY) {

        int textX = frameX + gamePanel.tileSize;
        int textY = frameY + gamePanel.tileSize * 3;

        currentDialogue = "Quit the game and\nreturn to the title screen?";

        for (String line: currentDialogue.split("\n")) {
            graphics2D.drawString(line, textX, textY);
            textY += 40;
        }

        // Yes
        String text = "Yes";
        textX = getXforCenteredText(text);
        textY += gamePanel.tileSize * 3;
        graphics2D.drawString(text, textX, textY);
        if (commandNumber == 0) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                subState = 0;
                gamePanel.gameState = GamePanel.GameState.title;
            }
        }

        // No
        text = "No";
        textX = getXforCenteredText(text);
        textY += gamePanel.tileSize;
        graphics2D.drawString(text, textX, textY);
        if (commandNumber == 1) {
            graphics2D.drawString(">", textX - 25, textY);
            if (gamePanel.keyHandler.enterPressed) {
                subState = 0;
                commandNumber = 4;
                gamePanel.resetGame(true);
            }
        }
    }

    private void drawGameOverScreen() {

        graphics2D.setColor(new Color(0, 0, 0, 150));
        graphics2D.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);

        int x;
        int y;
        String text;
        graphics2D.setFont(graphics2D.getFont().deriveFont(Font.BOLD, 110F));

        text = "GAME OVER";
        // Shadow
        graphics2D.setColor(Color.black);
        x = getXforCenteredText(text);
        y = gamePanel.tileSize * 4;
        graphics2D.drawString(text, x, y);
        // Main
        graphics2D.setColor(Color.white);
        graphics2D.drawString(text, x-4, y-4);

        // Retry
        graphics2D.setFont(graphics2D.getFont().deriveFont(50F));
        text = "Retry";
        x = getXforCenteredText(text);
        y += gamePanel.tileSize * 4;
        graphics2D.drawString(text, x, y);
        if (commandNumber == 0)
            graphics2D.drawString(">", x-40, y);

        // Back to the title screen
        text = "Quit";
        x = getXforCenteredText(text);
        y += 55;
        graphics2D.drawString(text, x, y);
        if (commandNumber == 1)
            graphics2D.drawString(">", x-40, y);
    }

    private void drawTransition() {

        counter++;
        graphics2D.setColor(new Color(0, 0, 0, counter * 5));
        graphics2D.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);

        if (counter == 50) {
            counter = 0;
            gamePanel.gameState = GamePanel.GameState.play;
            gamePanel.currentMap = gamePanel.eventHandler.temporaryMap;
            gamePanel.player.worldX = gamePanel.tileSize * gamePanel.eventHandler.temporaryColumn;
            gamePanel.player.worldY = gamePanel.tileSize * gamePanel.eventHandler.temporaryRow;
            gamePanel.eventHandler.previousEventX = gamePanel.player.worldX;
            gamePanel.eventHandler.previousEventY = gamePanel.player.worldY;
            gamePanel.changeArea();
        }
    }

    private void drawTradeScreen() {

        switch (subState) {
            case 0 -> trade_select();
            case 1 -> trade_buy();
            case 2 -> trade_sell();
        }

        gamePanel.keyHandler.enterPressed = false;
    }

    private void trade_select() {

        npc.dialogueSet = 0;
        drawDialogueScreen();

        // Draw window
        int x = gamePanel.tileSize * 15;
        int y = gamePanel.tileSize * 4;
        int width = gamePanel.tileSize * 3;
        int height = (int) (gamePanel.tileSize * 3.5);
        drawSubWindow(x, y, width, height);

        // Draw texts
        x += gamePanel.tileSize;
        y += gamePanel.tileSize;
        graphics2D.drawString("Buy", x, y);
        if (commandNumber == 0) {
            graphics2D.drawString(">", x - 24, y);
            if (gamePanel.keyHandler.enterPressed)
                subState = 1;
        }

        y += gamePanel.tileSize;
        graphics2D.drawString("Sell", x, y);
        if (commandNumber == 1) {
            graphics2D.drawString(">", x - 24, y);
            if (gamePanel.keyHandler.enterPressed)
                subState = 2;
        }

        y += gamePanel.tileSize;
        graphics2D.drawString("Leave", x, y);
        if (commandNumber == 2) {
            graphics2D.drawString(">", x - 24, y);
            if (gamePanel.keyHandler.enterPressed) {
                commandNumber = 0;
                npc.startDialogue(npc, 1);
            }
        }
    }

    private void trade_buy() {

        // Draw player inventory
        drawInventory(gamePanel.player, false);
        // Draw NPC inventory
        drawInventory(npc, true);

        // Draw hint window
        int x = gamePanel.tileSize * 2;
        int y = gamePanel.tileSize * 9;
        int width = gamePanel.tileSize * 6;
        int height = gamePanel.tileSize * 2;
        drawSubWindow(x, y, width, height);
        graphics2D.drawString("[ESC] Back", x+24, y+60);

        // Draw player coin window
        x = gamePanel.tileSize * 12;
        y = gamePanel.tileSize * 9;
        width = gamePanel.tileSize * 6;
        height = gamePanel.tileSize * 2;
        drawSubWindow(x, y, width, height);
        graphics2D.drawString("Your coin: " + gamePanel.player.coin, x+24, y+60);

        // Draw price window
        int itemIndex = getItemIndexOnSlot(npcSlotColumn, npcSlotRow);
        if (itemIndex < npc.inventory.size()) {

            x = (int) (gamePanel.tileSize * 5.5);
            y = (int) (gamePanel.tileSize * 5.5);
            width = (int) (gamePanel.tileSize * 2.5);
            height = gamePanel.tileSize;
            drawSubWindow(x, y, width, height);
            graphics2D.drawImage(coin, x+10, y+8, 32, 32, null);

            String text = Integer.toString(npc.inventory.get(itemIndex).price);
            x = getXforAlignToRightText(text, gamePanel.tileSize * 8 - 20);
            graphics2D.drawString(text, x, y+32);

            // Buy an item
            if (gamePanel.keyHandler.enterPressed) {
                if (npc.inventory.get(itemIndex).price > gamePanel.player.coin) {
                    subState = 0;
                    npc.startDialogue(npc, 2);
                } else {
                    if (gamePanel.player.canObtainItem(npc.inventory.get(itemIndex))) {
                        gamePanel.player.coin -= npc.inventory.get(itemIndex).price;
                    } else {
                        subState = 0;
                        npc.startDialogue(npc, 3);
                    }
                }
            }
        }
    }

    private void trade_sell() {

        // Draw player inventory
        drawInventory(gamePanel.player, true);

        // Draw hint window
        int x = gamePanel.tileSize * 2;
        int y = gamePanel.tileSize * 9;
        int width = gamePanel.tileSize * 6;
        int height = gamePanel.tileSize * 2;
        drawSubWindow(x, y, width, height);
        graphics2D.drawString("[ESC] Back", x+24, y+60);

        // Draw player coin window
        x = gamePanel.tileSize * 12;
        y = gamePanel.tileSize * 9;
        width = gamePanel.tileSize * 6;
        height = gamePanel.tileSize * 2;
        drawSubWindow(x, y, width, height);
        graphics2D.drawString("Your coin: " + gamePanel.player.coin, x+24, y+60);

        // Draw price window
        int itemIndex = getItemIndexOnSlot(playerSlotColumn, playerSlotRow);
        if (itemIndex < gamePanel.player.inventory.size()) {

            x = (int) (gamePanel.tileSize * 15.5);
            y = (int) (gamePanel.tileSize * 5.5);
            width = (int) (gamePanel.tileSize * 2.5);
            height = gamePanel.tileSize;
            drawSubWindow(x, y, width, height);
            graphics2D.drawImage(coin, x+10, y+8, 32, 32, null);

            String text = Integer.toString(gamePanel.player.inventory.get(itemIndex).price / 2);
            x = getXforAlignToRightText(text, gamePanel.tileSize * 18 - 20);
            graphics2D.drawString(text, x, y+32);

            // Sell an item
            if (gamePanel.keyHandler.enterPressed) {
                if (gamePanel.player.inventory.get(itemIndex) == gamePanel.player.currentWeapon ||
                        gamePanel.player.inventory.get(itemIndex) == gamePanel.player.currentShield) {
                    commandNumber = 0;
                    subState = 0;
                    gamePanel.gameState = GamePanel.GameState.dialogue;
                    npc.startDialogue(npc, 4);
                }
                else {
                    gamePanel.player.coin += gamePanel.player.inventory.get(itemIndex).price / 2;
                    if (gamePanel.player.inventory.get(itemIndex).amount > 1)
                        gamePanel.player.inventory.get(itemIndex).amount--;
                    else
                        gamePanel.player.inventory.remove(itemIndex);
                }
            }
        }
    }

    private void drawSleepScreen() {

        counter++;

        if (counter < 120) {

            gamePanel.environmentManager.lighting.filterAlpha += 0.01f;

            if (gamePanel.environmentManager.lighting.filterAlpha > 1f)
                gamePanel.environmentManager.lighting.filterAlpha = 1f;
        }
        else {

            gamePanel.environmentManager.lighting.filterAlpha -= 0.01f;

            if (gamePanel.environmentManager.lighting.filterAlpha <= 0f) {

                gamePanel.environmentManager.lighting.filterAlpha = 0f;
                counter = 0;

                gamePanel.environmentManager.lighting.dayState = Lighting.DayState.day;
                gamePanel.environmentManager.lighting.dayCounter = 0;
                gamePanel.gameState = GamePanel.GameState.play;
                gamePanel.player.getImage();
            }
        }
    }

    public int getItemIndexOnSlot(int slotColumn, int slotRow) {

        return slotColumn + (slotRow * 5);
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
        return (gamePanel.screenWidth / 2) - (length / 2);
    }

    private int getXforAlignToRightText(String text, int tailX) {

        int length = (int) graphics2D.getFontMetrics().getStringBounds(text, graphics2D).getWidth();
        return tailX - length;
    }
}
