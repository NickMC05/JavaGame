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

        // Player's collision box
        solidArea = new Rectangle();
        solidArea.x = 1;
        solidArea.y = 1;
        solidArea.width = 46;
        solidArea.height = 46;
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
            if (keyHandler.upPressed || keyHandler.downPressed ||
                keyHandler.leftPressed || keyHandler.rightPressed) {

                if (keyHandler.upPressed)
                    direction = "up";
                else if (keyHandler.downPressed)
                    direction = "down";
                else if (keyHandler.leftPressed)
                    direction = "left";
                else if (keyHandler.rightPressed)
                    direction = "right";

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
            }
            else {

                standCounter++;

                if (standCounter == 20) {

                    spriteNumber = 1;
                    standCounter = 0;
                }
            }
        }

        if (moving) {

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

            // Tile/Grid based movement not in use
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

            // String objectName = gamePanel.object[index].name;
            // switch (objectName) {
            //    case "...":
        }
    }

    public void interactNPC(int index) {

        if (gamePanel.keyHandler.enterPressed && index != 999) {

            gamePanel.gameState = GamePanel.GameState.dialogue;
            gamePanel.npc[index].speak();
        }

        gamePanel.keyHandler.enterPressed = false;
    }

    public void draw(Graphics2D graphics2D) {

        BufferedImage image = null;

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

        graphics2D.drawImage(image, screenX, screenY, null);

        // Display collision area
        // graphics2D.setColor(Color.red);
        // graphics2D.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
    }
}
