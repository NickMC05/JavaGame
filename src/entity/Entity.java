package entity;

import main.GamePanel;
import main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Entity {

    GamePanel gamePanel;

    public int worldX, worldY;
    public int speed;

    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public String direction;

    public int spriteCounter = 0;
    public int spriteNumber = 1;

    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;

    public int actionLockCounter = 0;

    String dialogues[] = new String[20];
    int dialogueIndex = 0;

    public Entity(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void setAction() {}

    public void speak() {

        if (dialogues[dialogueIndex] == null)
            dialogueIndex = 0;

        // Update UI dialogue text
        gamePanel.ui.currentDialogue = dialogues[dialogueIndex];
        dialogueIndex++;

        // Look at player
        switch (gamePanel.player.direction) {

            case "up"    -> direction = "down";
            case "down"  -> direction = "up";
            case "left"  -> direction = "right";
            case "right" -> direction = "left";
        }
    }

    public void update() {

        setAction();

        collisionOn = false;
        gamePanel.collisionChecker.checkTile(this);
        gamePanel.collisionChecker.checkObject(this, false);
        gamePanel.collisionChecker.checkPlayer(this);

        // If no collision, player can move
        if (collisionOn == false) {

            switch (direction) {

                case "up"    -> worldY -= speed;
                case "down"  -> worldY += speed;
                case "left"  -> worldX -= speed;
                case "right" -> worldX += speed;
            }
        }

        // Switch the sprite for animation
        spriteCounter++;
        if (spriteCounter > 12) {

            // TODO: refactor the hardcoded statements and magic number
            if (spriteNumber == 1)
                spriteNumber = 2;
            else if (spriteNumber == 2)
                spriteNumber = 1;

            spriteCounter = 0;
        }
    }

    public void draw(Graphics2D graphics2D) {

        BufferedImage image = null;

        int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
        int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

        // Render tiles that are visible in player camera
        if (worldX + gamePanel.tileSize > gamePanel.player.worldX - gamePanel.player.screenX &&
                worldX - gamePanel.tileSize < gamePanel.player.worldX + gamePanel.player.screenX &&
                worldY + gamePanel.tileSize > gamePanel.player.worldY - gamePanel.player.screenY &&
                worldY - gamePanel.tileSize < gamePanel.player.worldY + gamePanel.player.screenY) {

            // TODO: refactor the hardcoded sprite selection
            switch (direction) {

                case "up":
                    if (spriteNumber == 1)
                        image = up1;
                    else if (spriteNumber == 2) {
                        image = up2;
                    }
                    break;

                case "down":
                    if (spriteNumber == 1)
                        image = down1;
                    else if (spriteNumber == 2) {
                        image = down2;
                    }
                    break;

                case "left":
                    if (spriteNumber == 1)
                        image = left1;
                    else if (spriteNumber == 2) {
                        image = left2;
                    }
                    break;

                case "right":
                    if (spriteNumber == 1)
                        image = right1;
                    else if (spriteNumber == 2) {
                        image = right2;
                    }
                    break;
            }

            graphics2D.drawImage(image, screenX, screenY, gamePanel.tileSize, gamePanel.tileSize, null);
        }
    }

    public BufferedImage setup(String imagePath) {

        UtilityTool utilityTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = utilityTool.scaleImage(image, gamePanel.tileSize, gamePanel.tileSize);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return image;
    }
}
