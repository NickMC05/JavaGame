package entity;

import main.GamePanel;
import main.KeyHandler;
import object.OBJECT_Shield_Wood;
import object.OBJECT_Sword_Normal;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity {

    KeyHandler keyHandler;

    public final int screenX;
    public final int screenY;

    int standCounter = 0;
    int pixelCounter = 0;

    public boolean attackCancelled = false;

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

        attackArea.width = 36;
        attackArea.height = 36;

        setDefaultValues();
        getPlayerImage();
        getPlayerAttackImage();
    }

    public void setDefaultValues() {

        // Player's starting position and states
        worldX = gamePanel.tileSize * 23;
        worldY = gamePanel.tileSize * 21;
        speed = 4;
        direction = "down";

        // Player status
        level = 1;
        maxLife = 6;
        life = maxLife;
        strength = 1;
        dexterity = 1;
        exp = 0;
        nextLevelExp = 5;
        coin = 0;
        currentWeapon = new OBJECT_Sword_Normal(gamePanel);
        currentShield = new OBJECT_Shield_Wood(gamePanel);
        attack = getAttack();
        defense = getDefense();
    }

    public int getAttack() { return attack = strength * currentWeapon.attackValue; }

    public int getDefense() { return defense = dexterity * currentShield.defenseValue; }

    public void getPlayerImage() {

        up1 = setup("/player/boy_up_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/player/boy_up_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/player/boy_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/player/boy_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/player/boy_left_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/player/boy_left_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/player/boy_right_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/player/boy_right_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void getPlayerAttackImage() {

        attackUp1 = setup("/player/boy_attack_up_1", gamePanel.tileSize, gamePanel.tileSize*2);
        attackUp2 = setup("/player/boy_attack_up_2", gamePanel.tileSize, gamePanel.tileSize*2);
        attackDown1 = setup("/player/boy_attack_down_1", gamePanel.tileSize, gamePanel.tileSize*2);
        attackDown2 = setup("/player/boy_attack_down_2", gamePanel.tileSize, gamePanel.tileSize*2);
        attackLeft1 = setup("/player/boy_attack_left_1", gamePanel.tileSize*2, gamePanel.tileSize);
        attackLeft2 = setup("/player/boy_attack_left_2", gamePanel.tileSize*2, gamePanel.tileSize);
        attackRight1 = setup("/player/boy_attack_right_1", gamePanel.tileSize*2, gamePanel.tileSize);
        attackRight2 = setup("/player/boy_attack_right_2", gamePanel.tileSize*2, gamePanel.tileSize);
    }

    public void update() {

        if (!moving) {

            // Player attack
            if (attacking) {
                attacking();
            }
            // Update player facing direction and position
            else if (keyHandler.upPressed || keyHandler.downPressed || keyHandler.leftPressed || keyHandler.rightPressed || keyHandler.enterPressed) {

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
            }
            // Idle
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
            if (!collisionOn && !keyHandler.enterPressed) {
                switch (direction) {
                    case "up"    -> worldY -= speed;
                    case "down"  -> worldY += speed;
                    case "left"  -> worldX -= speed;
                    case "right" -> worldX += speed;
                }
            }

            if (keyHandler.enterPressed && !attackCancelled) {
                gamePanel.playSoundEffect(7);
                attacking = true;
                spriteCounter = 0;
            }

            attackCancelled = false;
            keyHandler.enterPressed = false;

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

    public void attacking() {

        spriteCounter++;

        if (spriteCounter <= 5) {
            spriteNumber = 1;
        }
        else if (spriteCounter <= 25) {
            spriteNumber = 2;

            // Save the current worldX, worldY, solidArea
            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = solidArea.width;
            int solidAreaHeight = solidArea.height;

            // Adjust player's worldX/Y for the attackArea
            switch (direction) {
                case "up":
                    worldY -= attackArea.height;
                    worldX += (solidArea.width - attackArea.width) / 2;
                    break;
                case "down":
                    worldY += solidArea.height;
                    worldX += (solidArea.width - attackArea.width) / 2;
                    break;
                case "left":
                    worldX -= attackArea.width;
                    worldY += (solidArea.height - attackArea.height) / 2;
                    break;
                case "right":
                    worldX += solidArea.width;
                    worldY += (solidArea.height - attackArea.height) / 2;
                    break;
            }

            // attackArea becomes solidArea
            solidArea.width = attackArea.width;
            solidArea.height = attackArea.height;

            // Check monster collision with the updated worldX, worldY, solidArea
            int monsterIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
            damageMonster(monsterIndex);

            // After checking collision, restore the original data
            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.width = solidAreaWidth;
            solidArea.height = solidAreaHeight;
        }
        else {
            spriteNumber = 1;
            spriteCounter = 0;
            attacking = false;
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

        if (keyHandler.enterPressed) {

            // Play NPC dialogue
            if (index != 999) {
                attackCancelled = true;
                gamePanel.gameState = GamePanel.GameState.dialogue;
                gamePanel.npc[index].speak();
            }
        }
    }

    public void contactMonster(int index) {

        if (index != 999) {

            if (!invincible) {

                gamePanel.playSoundEffect(6);

                int damage = Math.max(0, gamePanel.monster[index].attack - defense);
                life -= damage;

                invincible = true;
            }
        }
    }

    public void damageMonster(int index) {

        if (index != 999) {

            if (!gamePanel.monster[index].invincible) {

                gamePanel.playSoundEffect(5);

                int damage = Math.max(0, attack - gamePanel.monster[index].defense);
                gamePanel.monster[index].life -= damage;

                gamePanel.ui.addMessage(damage + " damage!");

                gamePanel.monster[index].invincible = true;
                gamePanel.monster[index].damageReaction();

                if (gamePanel.monster[index].life <= 0) {

                    gamePanel.monster[index].dying = true;
                    gamePanel.ui.addMessage("Killed the " + gamePanel.monster[index].name + "!");

                    exp += gamePanel.monster[index].exp;
                    gamePanel.ui.addMessage("Exp " + gamePanel.monster[index].exp + "!");

                    checkLevelUp();
                }
            }
        }
    }

    public void checkLevelUp() {

        if (exp >= nextLevelExp) {

            level++;
            nextLevelExp *= 2;
            maxLife += 2;
            strength++;
            dexterity++;
            attack = getAttack();
            defense = getDefense();

            gamePanel.playSoundEffect(8);
            gamePanel.gameState = GamePanel.GameState.dialogue;
            gamePanel.ui.currentDialogue = "You are level " + level + " now!\nYou feel stronger!";
        }
    }

    public void draw(Graphics2D graphics2D) {

        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        switch (direction) {

            case "up":
                if (!attacking) {
                    if (spriteNumber == 1) image = up1;
                    if (spriteNumber == 2) image = up2;
                } else {
                    tempScreenY = screenY - gamePanel.tileSize;
                    if (spriteNumber == 1) image = attackUp1;
                    if (spriteNumber == 2) image = attackUp2;
                }
                break;

            case "down":
                if (!attacking) {
                    if (spriteNumber == 1) image = down1;
                    if (spriteNumber == 2) image = down2;
                } else {
                    if (spriteNumber == 1) image = attackDown1;
                    if (spriteNumber == 2) image = attackDown2;
                }
                break;

            case "left":
                if (!attacking) {
                    if (spriteNumber == 1) image = left1;
                    if (spriteNumber == 2) image = left2;
                } else {
                    tempScreenX = screenX - gamePanel.tileSize;
                    if (spriteNumber == 1) image = attackLeft1;
                    if (spriteNumber == 2) image = attackLeft2;
                }
                break;

            case "right":
                if (!attacking) {
                    if (spriteNumber == 1) image = right1;
                    if (spriteNumber == 2) image = right2;
                } else {
                    if (spriteNumber == 1) image = attackRight1;
                    if (spriteNumber == 2) image = attackRight2;
                }
                break;

            default:
                image = down1;
                break;
        }

        // Invincible visual effect
        if (invincible)
            changeAlpha(graphics2D, 0.4f);

        graphics2D.drawImage(image, tempScreenX, tempScreenY, null);

        // Reset alpha
        changeAlpha(graphics2D, 1f);

        // [DEBUG] Display collision area
            // graphics2D.setColor(Color.red);
            // graphics2D.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);

        // [DEBUG] Invincible timer
            // graphics2D.setFont(new Font("Arial", Font.PLAIN, 26));
            // graphics2D.setColor(Color.white);
            // graphics2D.drawString("Invincible:"+invincibleCounter, 10, 400);

        // [DEBUG] AttackArea
            // tempScreenX = screenX + solidArea.x;
            // tempScreenY = screenY + solidArea.y;
            // switch(direction) {
            //     case "up":
            //         tempScreenY = screenY + solidArea.y - attackArea.height;
            //         tempScreenX = screenX + solidArea.x + (solidArea.width - attackArea.width) / 2;
            //         break;
            //     case "down":
            //         tempScreenY = screenY + solidArea.y + solidArea.height;
            //         tempScreenX = screenX + solidArea.x + (solidArea.width - attackArea.width) / 2;
            //         break;
            //     case "left":
            //         tempScreenX = screenX + solidArea.x - attackArea.width;
            //         tempScreenY = screenY + solidArea.y + (solidArea.height - attackArea.height) / 2;
            //         break;
            //     case "right":
            //         tempScreenX = screenX + solidArea.x + solidArea.width;
            //         tempScreenY = screenY + solidArea.y + (solidArea.height - attackArea.height) / 2;
            //         break;
            // }
            // graphics2D.setColor(Color.red);
            // graphics2D.setStroke(new BasicStroke(1));
            // graphics2D.drawRect(tempScreenX, tempScreenY, attackArea.width, attackArea.height);
    }
}
