package entity;

import main.GamePanel;
import main.KeyHandler;
import main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {

    KeyHandler keyHandler;

    public final int screenX;
    public final int screenY;

    int standCounter = 0;
    int pixelCounter = 0;

    boolean moving = false;

    public Player(GamePanel gamePanel, KeyHandler keyHandler) {

        super(gamePanel);

        this.gamePanel = gamePanel;
        this.keyHandler = keyHandler;

        screenX = (gamePanel.screenWidth / 2) - (gamePanel.tileSize / 2);
        screenY = (gamePanel.screenHeight / 2) - (gamePanel.tileSize / 2);

        solidArea.x = 11;
        solidArea.y = 21;
        solidArea.width = 26;
        solidArea.height = 21;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues() {

        // Player's starting position and states
        worldX = gamePanel.tileSize * 23;
        worldY = gamePanel.tileSize * 21;
        speed = 4;
        direction = "down";

        // Player status
        maxLife = 6;
        life = maxLife;
    }

    public void getPlayerImage() {

        up1 = setup("/player/boy_up_1");
        up2 = setup("/player/boy_up_2");
        down1 = setup("/player/boy_down_1");
        down2 = setup("/player/boy_down_2");
        left1 = setup("/player/boy_left_1");
        left2 = setup("/player/boy_left_2");
        right1 = setup("/player/boy_right_1");
        right2 = setup("/player/boy_right_2");
    }

    public void update() {

        if (!moving) {

            // Update player facing direction and position
            if (keyHandler.upPressed || keyHandler.downPressed || keyHandler.leftPressed || keyHandler.rightPressed) {

                if      (keyHandler.upPressed)    direction = "up";
                else if (keyHandler.downPressed)  direction = "down";
                else if (keyHandler.leftPressed)  direction = "left";
                else if (keyHandler.rightPressed) direction = "right";

                moving = true;

                // Check tile collision
                collisionOn = false;
                gamePanel.collisionChecker.checkTile(this);

                // Check object collision
                int objectIndex = gamePanel.collisionChecker.checkObject(this, true);
                pickUpObject(objectIndex);

                // Check NPC collision
                int npcIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.npc);
                interactNPC(npcIndex);

                // Check monster collision
                int monsterIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
                contactMonster(monsterIndex);

                // Check event
                gamePanel.eventHandler.checkEvent();

                gamePanel.keyHandler.enterPressed = false;
            }
            else {
                standCounter++;
                if (standCounter == 20) {
                    spriteNumber = 1;
                    standCounter = 0;
                }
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

        if (moving) {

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

            // Tile/Grid based movement (not in use)
                // pixelCounter += speed;
                // if (pixelCounter == 48) {
                //     moving = false;
                //     pixelCounter = 0;
                // }
            moving = false;
        }
    }

    public void pickUpObject(int index) {

        if (index != 999) {

            // Object interaction (not in use)
                // String objectName = gamePanel.object[index].name;
                // switch (objectName) {
                //    case "...":
        }
    }

    public void interactNPC(int index) {

        // Play NPC dialogue
        if (gamePanel.keyHandler.enterPressed && index != 999) {
            gamePanel.gameState = GamePanel.GameState.dialogue;
            gamePanel.npc[index].speak();
        }
    }

    public void contactMonster(int index) {

        if (index != 999) {

            if (!invincible) {

                life -= 1;
                invincible = true;
            }
        }
    }

    public void draw(Graphics2D graphics2D) {

        // Get either 1st or 2nd sprite for animation
        BufferedImage image = switch (direction) {
            case "up"    -> spriteNumber == 1 ? up1 : up2;
            case "down"  -> spriteNumber == 1 ? down1 : down2;
            case "left"  -> spriteNumber == 1 ? left1 : left2;
            case "right" -> spriteNumber == 1 ? right1 : right2;
            default      -> down1;
        };

        // Invincible visual effect
        if (invincible)
            graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));

        graphics2D.drawImage(image, screenX, screenY, null);

        // Reset alpha
        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

        // [DEBUG] Display collision area
            // graphics2D.setColor(Color.red);
            // graphics2D.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);

        // [DEBUG] Invincible timer
            // graphics2D.setFont(new Font("Arial", Font.PLAIN, 26));
            // graphics2D.setColor(Color.white);
            // graphics2D.drawString("Invincible:"+invincibleCounter, 10, 400);
    }
}
