package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {

    GamePanel gamePanel;
    KeyHandler keyHandler;

    public final int screenX;
    public final int screenY;

    public int hasKey = 0;

    int standCounter = 0;
    int pixelCounter = 0;

    boolean moving = false;

    public Player(GamePanel gamePanel, KeyHandler keyHandler) {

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

        try {
            // TODO: refactor the hardcoded image loader
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up_2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_down_2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_left_2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_right_2.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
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

            pixelCounter += speed;
            if (pixelCounter == 48) {
                moving = false;
                pixelCounter = 0;
            }
        }
    }

    public void pickUpObject(int index) {

        if (index != 999) {

            String objectName = gamePanel.object[index].name;

            switch (objectName) {

                case "Key":
                    gamePanel.playSoundEffect(1);
                    hasKey++;
                    gamePanel.object[index] = null;
                    gamePanel.ui.showMessage("You got a key!");
                    break;

                case "Door":
                    if (hasKey > 0) {
                        gamePanel.playSoundEffect(3);
                        gamePanel.object[index] = null;
                        hasKey--;
                        gamePanel.ui.showMessage("You opened the door!");
                    } else {
                        gamePanel.ui.showMessage("You need a key!");                    }
                    break;

                case "Boots":
                    gamePanel.playSoundEffect(2);
                    speed += 2;
                    gamePanel.object[index] = null;
                    gamePanel.ui.showMessage("Speed up!");
                    break;

                case "Chest":
                    gamePanel.ui.gameFinished = true;
                    gamePanel.stopMusic();
                    gamePanel.playSoundEffect(4);
                    break;
            }
        }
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

        graphics2D.drawImage(image, screenX, screenY, gamePanel.tileSize, gamePanel.tileSize, null);

        // Display collision area
        // graphics2D.setColor(Color.red);
        // graphics2D.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
    }
}
