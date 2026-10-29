package entity;

import main.GamePanel;
import main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Entity {

    GamePanel gamePanel;

    // Images
    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
    public BufferedImage image, image2, image3;

    // Collision
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collision = false;

    // Dialogue
    String dialogues[] = new String[20];

    // State
    public int worldX, worldY;
    public String direction = "down";
    public int spriteNumber = 1;
    int dialogueIndex = 0;
    public boolean collisionOn = false;
    public boolean invincible = false;
    boolean attacking = false;

    // Counter
    public int spriteCounter = 0;
    public int actionLockCounter = 0;
    public int invincibleCounter = 0;

    // Character attributes
    public Type type;
    public String name;
    public int speed;
    public int maxLife;
    public int life;

    // Entity type
    public enum Type {
        player,
        npc,
        monster
    }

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

        // Collision check
        collisionOn = false;
        gamePanel.collisionChecker.checkTile(this);
        gamePanel.collisionChecker.checkObject(this, false);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.npc);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
        boolean contactPlayer = gamePanel.collisionChecker.checkPlayer(this);

        // Give damage to player if applicable
        if (this.type == Type.monster && contactPlayer && !gamePanel.player.invincible) {
            gamePanel.player.life -= 1;
            gamePanel.player.invincible = true;
        }

        // If no collision, player can move
        if (!collisionOn) {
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

        // Invincible timer
        if (invincible) {
            invincibleCounter++;
            if (invincibleCounter > 60) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    public void draw(Graphics2D graphics2D) {

        int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
        int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

        // Render tiles that are visible in player camera
        if (worldX + gamePanel.tileSize > gamePanel.player.worldX - gamePanel.player.screenX &&
            worldX - gamePanel.tileSize < gamePanel.player.worldX + gamePanel.player.screenX &&
            worldY + gamePanel.tileSize > gamePanel.player.worldY - gamePanel.player.screenY &&
            worldY - gamePanel.tileSize < gamePanel.player.worldY + gamePanel.player.screenY) {

            // Selects the sprite based on direction and animation frame
            BufferedImage image = switch (direction) {
                case "up"    -> spriteNumber == 1 ? up1 : up2;
                case "down"  -> spriteNumber == 1 ? down1 : down2;
                case "left"  -> spriteNumber == 1 ? left1 : left2;
                case "right" -> spriteNumber == 1 ? right1 : right2;
                default      -> down1;
            };

            // Invincible visual effect
            if (invincible)
                graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));

            graphics2D.drawImage(image, screenX, screenY, gamePanel.tileSize, gamePanel.tileSize, null);

            // Reset alpha
            graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        }
    }

    public BufferedImage setup(String imagePath, int width, int height) {

        // Loads a sprite image from resources and scales it to the game's tile size
        UtilityTool utilityTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = utilityTool.scaleImage(image, width, height);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return image;
    }
}
