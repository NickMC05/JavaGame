package entity;

import main.GamePanel;
import main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Entity {

    GamePanel gamePanel;
    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
    public BufferedImage guardUp, guardDown, guardLeft, guardRight;
    public BufferedImage image, image2, image3;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collision = false;
    public String dialogues[][] = new String[20][20];
    public Entity attacker;
    public Entity linkedEntity;

    // State
    public int worldX, worldY;
    public String direction = "down";
    public int spriteNumber = 1;
    public int dialogueSet = 0;
    public int dialogueIndex = 0;
    public boolean collisionOn = false;
    public boolean invincible = false;
    public boolean attacking = false;
    public boolean alive = true;
    public boolean dying = false;
    boolean hpBarOn = false;
    public boolean onPath = false;
    public boolean knockBack = false;
    public String knockBackDirection;
    public boolean guarding = false;
    public boolean transparent = false;
    public boolean offBalance = false;
    public Entity loot;
    public boolean opened = false;
    public boolean inRage = false;

    // Counter
    public int spriteCounter = 0;
    public int actionLockCounter = 0;
    public int invincibleCounter = 0;
    public int shotAvailableCounter = 0;
    int dyingCounter = 0;
    int hpBarCounter = 0;
    int knockBackCounter = 0;
    public int guardCounter = 0;
    int offBalanceCounter = 0;

    // Character attributes
    public String name;
    public int defaultSpeed;
    public int speed;
    public int maxLife;
    public int life;
    public int maxMana;
    public int mana;
    public int level;
    public int strength;
    public int dexterity;
    public int attack;
    public int defense;
    public int exp;
    public int nextLevelExp;
    public int coin;
    public int motion1_duration;
    public int motion2_duration;
    public Entity currentWeapon;
    public Entity currentShield;
    public Entity currentLight;
    public Projectile projectile;

    // Item attributes
    public ArrayList<Entity> inventory = new ArrayList<>();
    public final int maxInventorySize = 20;
    public int value;
    public int attackValue;
    public int defenseValue;
    public String description = "";
    public int useCost;
    public int price;
    public int knockBackPower = 0;
    public boolean stackable = false;
    public int amount = 1;
    public int lightRadius;

    // Entity type
    public enum Type {
        player,
        npc,
        monster,
        sword,
        axe,
        shield,
        consumable,
        pickupOnly,
        obstacle,
        light,
        pickaxe
    }
    public Type type;

    public Entity(GamePanel gamePanel) { this.gamePanel = gamePanel; }

    public int getLeftX() { return worldX + solidArea.x; }

    public int getRightX() { return worldX + solidArea.x + solidArea.width; }

    public int getTopY() { return worldY + solidArea.y; }

    public int getBottomY() { return worldY + solidArea.y + solidArea.height; }

    public int getColumn() { return (worldX + solidArea.x) / gamePanel.tileSize; }

    public int getRow() { return (worldY + solidArea.y) / gamePanel.tileSize; }

    public int getCenterX() { return worldX + up1.getWidth() / 2; }

    public int getCenterY() { return worldY + left1.getHeight() / 2; }

    public int getXdistance(Entity target) { return Math.abs(getCenterX() - target.worldX); }

    public int getYdistance(Entity target) { return Math.abs(getCenterY() - target.worldY); }

    public int getTileDistance(Entity target) { return (getXdistance(target) + getYdistance(target)) / gamePanel.tileSize; }

    public int getGoalColumn(Entity target) { return (gamePanel.player.worldX + gamePanel.player.solidArea.x) / gamePanel.tileSize; }

    public int getGoalRow(Entity target) { return (gamePanel.player.worldY + gamePanel.player.solidArea.y) / gamePanel.tileSize; }

    public void resetCounter() {

        spriteCounter = 0;
        actionLockCounter = 0;
        invincibleCounter = 0;
        shotAvailableCounter = 0;
        dyingCounter = 0;
        hpBarCounter = 0;
        knockBackCounter = 0;
        guardCounter = 0;
        offBalanceCounter = 0;
    }

    public void setLoot(Entity loot) {}

    public void setAction() {}

    public void move(String direction) {}

    public void damageReaction() {}

    public void speak() {}

    public void facePlayer() {

        switch (gamePanel.player.direction) {
            case "up"    -> direction = "down";
            case "down"  -> direction = "up";
            case "left"  -> direction = "right";
            case "right" -> direction = "left";
        }
    }

    public void startDialogue(Entity entity, int setNumber) {

        gamePanel.gameState = GamePanel.GameState.dialogue;
        gamePanel.ui.npc = entity;
        dialogueSet = setNumber;
    }

    public void interact() {}

    public boolean use(Entity entity) { return false; }

    public void checkDrop() {}

    public void dropItem(Entity droppedItem) {

        for (int i = 0; i < gamePanel.object[1].length; i++) {
            if (gamePanel.object[gamePanel.currentMap][i] == null) {
                gamePanel.object[gamePanel.currentMap][i] = droppedItem;
                gamePanel.object[gamePanel.currentMap][i].worldX = worldX;
                gamePanel.object[gamePanel.currentMap][i].worldY = worldY;
                break;
            }
        }
    }

    public Color getParticleColor() { return null; }

    public int getParticleSize() { return 0; }

    public int getParticleSpeed() { return 0; }

    public int getParticleMaxLife() { return 0; }

    public void generateParticle(Entity generator, Entity target) {

        Color color = generator.getParticleColor();
        int size = generator.getParticleSize();
        int speed = generator.getParticleSpeed();
        int maxLife = generator.getParticleMaxLife();

        Particle particle1 = new Particle(gamePanel, target, color, size, speed, maxLife, -1, -1);
        Particle particle2 = new Particle(gamePanel, target, color, size, speed, maxLife, 1, -1);
        Particle particle3 = new Particle(gamePanel, target, color, size, speed, maxLife, -2, 1);
        Particle particle4 = new Particle(gamePanel, target, color, size, speed, maxLife, 2, 1);
        gamePanel.particleList.add(particle1);
        gamePanel.particleList.add(particle2);
        gamePanel.particleList.add(particle3);
        gamePanel.particleList.add(particle4);
    }

    public void checkCollision() {

        collisionOn = false;
        gamePanel.collisionChecker.checkTile(this);
        gamePanel.collisionChecker.checkObject(this, false);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.npc);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.interactiveTile);
        boolean contactPlayer = gamePanel.collisionChecker.checkPlayer(this);

        // Give damage to player if applicable
        if (this.type == Type.monster && contactPlayer && !gamePanel.player.invincible)
            damagePlayer(attack);
    }

    public void update() {

        if (knockBack) {

            checkCollision();

            if (collisionOn) {

                knockBackCounter = 0;
                knockBack = false;
                speed = defaultSpeed;
            }
            else {

                switch (knockBackDirection) {

                    case "up"    -> worldY -= speed;
                    case "down"  -> worldY += speed;
                    case "left"  -> worldX -= speed;
                    case "right" -> worldX += speed;
                }
            }

            knockBackCounter++;

            if (knockBackCounter == 10) {

                knockBackCounter = 0;
                knockBack = false;
                speed = defaultSpeed;
            }
        }
        if (attacking) {

            attacking();
        }
        else {

            setAction();
            checkCollision();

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
            if (spriteCounter > 24) {
                if (spriteNumber == 1)
                    spriteNumber = 2;
                else if (spriteNumber == 2)
                    spriteNumber = 1;
                spriteCounter = 0;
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

        // Projectile cooldown
        if (shotAvailableCounter < 30)
            shotAvailableCounter++;
    }

    public void checkAttackOrNot(int rate, int straight, int horizontal) {

        boolean targetInRange = false;
        int xDistance = getXdistance(gamePanel.player);
        int yDistance = getYdistance(gamePanel.player);

        switch (direction) {

            case "up":
                if(gamePanel.player.getCenterY() < getCenterY() && yDistance < straight && xDistance < horizontal)
                    targetInRange = true;
                break;

            case "down":
                if(gamePanel.player.getCenterY() > getCenterY() && yDistance < straight && xDistance < horizontal)
                    targetInRange = true;
                break;

            case "left":
                if(gamePanel.player.getCenterX() < getCenterX() && xDistance < straight && yDistance < horizontal)
                    targetInRange = true;
                break;

            case "right":
                if(gamePanel.player.getCenterX() > getCenterX() && xDistance < straight && yDistance < horizontal)
                    targetInRange = true;
                break;
        }

        if (targetInRange) {

            // Check if it initiates an attack
            int i = new Random().nextInt(rate);

            if (i == 0) {

                attacking = true;
                spriteNumber = 1;
                spriteCounter = 0;
                shotAvailableCounter = 0;
            }
        }
    }

    public void checkShootOrNot(int rate, int shotInterval) {

        int i = new Random().nextInt(rate);

        if (i == 0 && !projectile.alive && shotAvailableCounter == shotInterval) {

            projectile.set(worldX, worldY, direction, true, this);

            for (int ii = 0; ii < gamePanel.projectile[1].length; ii++) {

                if (gamePanel.projectile[gamePanel.currentMap][ii] == null) {
                    gamePanel.projectile[gamePanel.currentMap][ii] = projectile;

                    break;
                }
            }
            shotAvailableCounter = 0;
        }
    }

    public void checkStartChasingOrNot(Entity target, int distance, int rate) {

        if (getTileDistance(target) < distance) {

            int i = new Random().nextInt(rate);
            if (i == 0)
                onPath = true;
        }
    }

    public void checkStopChasingOrNot(Entity target, int distance, int rate) {

        if (getTileDistance(target) > distance) {

            int i = new Random().nextInt(rate);
            if (i == 0)
                onPath = false;
        }
    }

    public void getRandomDirection(int interval) {

        actionLockCounter++;

        if (actionLockCounter == interval) {

            Random random = new Random();
            int number = random.nextInt(4);

            switch (number) {

                case 0 -> direction = "up";
                case 1 -> direction = "down";
                case 2 -> direction = "left";
                case 3 -> direction = "right";
            }

            actionLockCounter = 0;
        }
    }

    public void moveTowardPlayer(int interval) {

        actionLockCounter++;

        if (actionLockCounter > interval) {

            if (getXdistance(gamePanel.player) > getYdistance(gamePanel.player)) {

                if (gamePanel.player.getCenterX() < getCenterX())
                    direction = "left";
                else
                    direction = "right";
            }
            else if (getXdistance(gamePanel.player) < getYdistance(gamePanel.player)) {

                if (gamePanel.player.getCenterY() < getCenterY())
                    direction = "up";
                else
                    direction = "down";
            }

            actionLockCounter = 0;
        }
    }

    public String getOppositeDirection(String direction) {

        String oppositeDirection = "";

        switch(direction) {

            case "up"    -> oppositeDirection = "down";
            case "down"  -> oppositeDirection = "up";
            case "left"  -> oppositeDirection = "right";
            case "right" -> oppositeDirection = "left";
        }

        return oppositeDirection;
    }

    public void attacking() {

        spriteCounter++;

        if (spriteCounter <= motion1_duration) {
            spriteNumber = 1;
        }
        else if (spriteCounter <= motion2_duration) {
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

            if (type == Type.monster) {

                if (gamePanel.collisionChecker.checkPlayer(this))
                    damagePlayer(attack);

            // Player
            } else {

                // Check monster collision with the updated worldX, worldY, solidArea
                int monsterIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
                gamePanel.player.damageMonster(monsterIndex, this, attack, currentWeapon.knockBackPower);

                int interactiveTileIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.interactiveTile);
                gamePanel.player.damageInteractiveTile(interactiveTileIndex);

                int projectileIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.projectile);
                gamePanel.player.damageProjectile(projectileIndex);
            }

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

    public void damagePlayer(int attack) {

        if (!gamePanel.player.invincible) {

            int damage = Math.max(0, attack - gamePanel.player.defense);

            // Get an opposite direction of this attacker
            String canGuardDirection = getOppositeDirection(direction);

            if (gamePanel.player.guarding && gamePanel.player.direction.equals(canGuardDirection)) {

                // Parry
                if (gamePanel.player.guardCounter < 10) {

                    damage = 0;
                    gamePanel.playSoundEffect(16);
                    setKnockBack(this, gamePanel.player, knockBackPower);
                    offBalance = true;
                    spriteCounter -= 60;
                }
                // Normal guard
                else {

                    damage /= 3;
                    gamePanel.playSoundEffect(15);
                }
            }
            else {

                // Not guarding
                gamePanel.playSoundEffect(6);
                if (damage < 1)
                    damage = 1;
            }

            if (damage != 0) {

                gamePanel.player.transparent = true;
                setKnockBack(gamePanel.player, this, knockBackPower);
            }

            gamePanel.player.life -= damage;
            gamePanel.player.invincible = true;
        }
    }

    public void setKnockBack(Entity target, Entity attacker, int knockBackPower) {

        this.attacker = attacker;
        target.knockBackDirection = attacker.direction;
        target.speed += knockBackPower;
        target.knockBack = true;
    }

    public void draw(Graphics2D graphics2D) {

        int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
        int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

        // Render tiles that are visible in player camera
        if (worldX + gamePanel.tileSize * 5 > gamePanel.player.worldX - gamePanel.player.screenX &&
            worldX - gamePanel.tileSize < gamePanel.player.worldX + gamePanel.player.screenX &&
            worldY + gamePanel.tileSize * 5 > gamePanel.player.worldY - gamePanel.player.screenY &&
            worldY - gamePanel.tileSize < gamePanel.player.worldY + gamePanel.player.screenY) {

            BufferedImage image = null;
            int tempScreenX = screenX;
            int tempScreenY = screenY;

            switch (direction) {

                case "up":
                    if (!attacking) {
                        if (spriteNumber == 1) image = up1;
                        if (spriteNumber == 2) image = up2;
                    } else {
                        tempScreenY = screenY - up1.getHeight();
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
                        tempScreenX = screenX - left1.getWidth();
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

            // Monster HP bar
            if (type == Type.monster && hpBarOn) {

                double oneScale = (double) gamePanel.tileSize / maxLife;
                double hpBarValue = oneScale * Math.max(0, life);

                graphics2D.setColor(new Color(35, 35, 35));
                graphics2D.fillRect(screenX-1, screenY-16, gamePanel.tileSize+2, 12);

                graphics2D.setColor(new Color(255, 0, 30));
                graphics2D.fillRect(screenX, screenY - 15, (int)hpBarValue, 10);

                hpBarCounter++;

                if (hpBarCounter > 600) {
                    hpBarOn = false;
                    hpBarCounter = 0;
                }
            }

            if (invincible) {
                hpBarOn = true;
                hpBarCounter = 0;
                changeAlpha(graphics2D, 0.4f);
            }

            if (dying)
                dyingAnimation(graphics2D);

            graphics2D.drawImage(image, tempScreenX, tempScreenY, null);

            // Reset alpha
            changeAlpha(graphics2D, 1f);
        }
    }

    public void dyingAnimation(Graphics2D graphics2D) {

        dyingCounter++;

        if      (dyingCounter <= 5)  changeAlpha(graphics2D, 0f);
        else if (dyingCounter <= 10) changeAlpha(graphics2D, 1f);
        else if (dyingCounter <= 15) changeAlpha(graphics2D, 0f);
        else if (dyingCounter <= 20) changeAlpha(graphics2D, 1f);
        else if (dyingCounter <= 25) changeAlpha(graphics2D, 0f);
        else if (dyingCounter <= 30) changeAlpha(graphics2D, 1f);
        else if (dyingCounter <= 35) changeAlpha(graphics2D, 0f);
        else if (dyingCounter <= 40) changeAlpha(graphics2D, 1f);
        else {
            alive = false;
        }
    }

    public void changeAlpha(Graphics2D graphics2D, float alphaValue) {

        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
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

    public void searchPath(int goalCol, int goalRow) {

        int startCol = (worldX + solidArea.x) / gamePanel.tileSize;
        int startRow = (worldY + solidArea.y) / gamePanel.tileSize;

        gamePanel.pathFinder.setNodes(startCol, startRow, goalCol, goalRow);

        if (gamePanel.pathFinder.search()) {

            // Next worldX and worldY
            int nextX = gamePanel.pathFinder.pathList.get(0).column * gamePanel.tileSize;
            int nextY = gamePanel.pathFinder.pathList.get(0).row * gamePanel.tileSize;

            // Entity solid area position
            int entityLeftX = worldX + solidArea.x;
            int entityRightX = worldX + solidArea.x + solidArea.width;
            int entityTopY = worldY + solidArea.y;
            int entityBottomY = worldY + solidArea.y + solidArea.height;

            if (entityTopY > nextY && entityLeftX >= nextX && entityRightX < nextX + gamePanel.tileSize) {
                direction = "up";
            }
            else if (entityTopY < nextY && entityLeftX >= nextX && entityRightX < nextX + gamePanel.tileSize) {
                direction = "down";
            }
            else if (entityTopY >= nextY && entityBottomY < nextY + gamePanel.tileSize) {
                // Left or right
                if (entityLeftX > nextX)
                    direction = "left";
                else if (entityLeftX < nextX)
                    direction = "right";
            }
            else if (entityTopY > nextY && entityLeftX > nextX) {
                // Up or left
                direction = "up";
                checkCollision();

                if (collisionOn)
                    direction = "left";
            }
            else if (entityTopY > nextY && entityLeftX < nextX) {
                // Up or right
                direction = "up";
                checkCollision();

                if (collisionOn)
                    direction = "right";
            }
            else if (entityTopY < nextY && entityLeftX > nextX) {
                // Down or left
                direction = "down";
                checkCollision();

                if (collisionOn)
                    direction = "left";
            }
            else if (entityTopY < nextY && entityLeftX < nextX) {
                // Down or right
                direction = "down";
                checkCollision();

                if (collisionOn)
                    direction = "right";
            }

            // If reach the goal, stop the reach
                // int nextColumn = gamePanel.pathFinder.pathList.get(0).column;
                // int nextRow = gamePanel.pathFinder.pathList.get(0).row;
                // if (nextColumn == goalCol && nextRow == goalRow)
                //     onPath = false;
        }
    }

    public int getDetected(Entity user, Entity target[][], String targetName) {

        int index = 999;

        // Check the surrounding object
        int nextWorldX = user.getLeftX();
        int nextWorldY = user.getTopY();

        switch (user.direction) {

            case "up"    -> nextWorldY = user.getTopY() - user.speed;
            case "down"  -> nextWorldY = user.getBottomY() + user.speed;
            case "left"  -> nextWorldX = user.getLeftX() - user.speed;
            case "right" -> nextWorldX = user.getRightX() + user.speed;
        }

        int column = nextWorldX / gamePanel.tileSize;
        int row = nextWorldY / gamePanel.tileSize;

        for (int i = 0; i < target[1].length; i++) {

            if (target[gamePanel.currentMap][i] != null &&
                target[gamePanel.currentMap][i].getColumn() == column &&
                target[gamePanel.currentMap][i].getRow() == row &&
                target[gamePanel.currentMap][i].name.equals(targetName)) {

                index = i;
                break;
            }
        }

        return index;
    }
}
