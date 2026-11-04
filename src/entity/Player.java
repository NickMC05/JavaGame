package entity;

import main.GamePanel;
import main.KeyHandler;
import object.light.OBJECT_Lantern;
import object.projectiles.OBJECT_Fireball;
import object.item.OBJECT_Key;
import object.shields.OBJECT_Shield_Wood;
import object.weapons.OBJECT_Axe;
import object.weapons.OBJECT_Sword_Normal;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity {

    KeyHandler keyHandler;
    public final int screenX;
    public final int screenY;
    int standCounter = 0;
    public boolean attackCancelled = false;
    public boolean lightUpdated = false;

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
    }

    public void setDefaultValues() {

        // Player's starting position and states
        // worldX = gamePanel.tileSize * 23;
        // worldY = gamePanel.tileSize * 21;
        // [TEST]
        worldX = gamePanel.tileSize * 8;
        worldY = gamePanel.tileSize * 8;
        defaultSpeed = 4;
        speed = defaultSpeed;
        direction = "down";

        // Player status
        level = 1;
        maxLife = 20;
        life = maxLife;
        maxMana = 4;
        mana = maxMana;
        strength = 1;
        dexterity = 1;
        exp = 0;
        nextLevelExp = 5;
        coin = 350;
        currentWeapon = new OBJECT_Sword_Normal(gamePanel);
        currentShield = new OBJECT_Shield_Wood(gamePanel);
        currentLight = null;
        projectile = new OBJECT_Fireball(gamePanel);
        attack = getAttack();
        defense = getDefense();

        getImage();
        getAttackImage();
        getGuardImage();
        setItems();
        setDialogue();
    }

    public void setDefaultPositions() {

        gamePanel.currentMap = 0;
        worldX = gamePanel.tileSize * 23;
        worldY = gamePanel.tileSize * 21;
        direction = "down";
    }

    public void setDialogue() {

        dialogues[0][0] = "You are level " + level + " now!\nYou feel stronger!";
    }

    public void restoreStatus() {

        life = maxLife;
        mana = maxMana;
        invincible = false;
        transparent = false;
        attacking = false;
        guarding = false;
        knockBack = false;
        lightUpdated = true;
        speed = defaultSpeed;
    }

    public void setItems() {

        inventory.clear();
        inventory.add(currentWeapon);
        inventory.add(currentShield);
        inventory.add(new OBJECT_Axe(gamePanel));
        inventory.add(new OBJECT_Key(gamePanel));
        // [TEST]
        inventory.add(new OBJECT_Lantern(gamePanel));
    }

    public int getAttack() {

        attackArea = currentWeapon.attackArea;
        motion1_duration = currentWeapon.motion1_duration;
        motion2_duration = currentWeapon.motion2_duration;
        return attack = strength * currentWeapon.attackValue;
    }

    public int getDefense() { return defense = dexterity * currentShield.defenseValue; }

    public int getCurrentWeaponSlot() {

        int currentWeaponSlot = 0;

        for (int i = 0; i < inventory.size(); i++) {

            if (inventory.get(i) == currentWeapon)
                currentWeaponSlot = i;
        }

        return currentWeaponSlot;
    }

    public int getCurrentShieldSlot() {

        int currentShieldSlot = 0;

        for (int i = 0; i < inventory.size(); i++) {

            if (inventory.get(i) == currentShield)
                currentShieldSlot = i;
        }

        return currentShieldSlot;
    }

    public void getImage() {

        up1 = setup("/player/boy_up_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/player/boy_up_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/player/boy_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/player/boy_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/player/boy_left_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/player/boy_left_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/player/boy_right_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/player/boy_right_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void getSleepingImage(BufferedImage image) {

        up1 = image;
        up2 = image;
        down1 = image;
        down2 = image;
        left1 = image;
        left2 = image;
        right1 = image;
        right2 = image;
    }

    public void getAttackImage() {

        if (currentWeapon.type == Type.sword) {
            attackUp1 = setup("/player/boy_attack_up_1", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackUp2 = setup("/player/boy_attack_up_2", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackDown1 = setup("/player/boy_attack_down_1", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackDown2 = setup("/player/boy_attack_down_2", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackLeft1 = setup("/player/boy_attack_left_1", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackLeft2 = setup("/player/boy_attack_left_2", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackRight1 = setup("/player/boy_attack_right_1", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackRight2 = setup("/player/boy_attack_right_2", gamePanel.tileSize * 2, gamePanel.tileSize);
        }
        else if (currentWeapon.type == Type.axe) {
            attackUp1 = setup("/player/boy_axe_up_1", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackUp2 = setup("/player/boy_axe_up_2", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackDown1 = setup("/player/boy_axe_down_1", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackDown2 = setup("/player/boy_axe_down_2", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackLeft1 = setup("/player/boy_axe_left_1", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackLeft2 = setup("/player/boy_axe_left_2", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackRight1 = setup("/player/boy_axe_right_1", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackRight2 = setup("/player/boy_axe_right_2", gamePanel.tileSize * 2, gamePanel.tileSize);
        }
        else if (currentWeapon.type == Type.pickaxe) {
            attackUp1 = setup("/player/boy_pick_up_1", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackUp2 = setup("/player/boy_pick_up_2", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackDown1 = setup("/player/boy_pick_down_1", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackDown2 = setup("/player/boy_pick_down_2", gamePanel.tileSize, gamePanel.tileSize * 2);
            attackLeft1 = setup("/player/boy_pick_left_1", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackLeft2 = setup("/player/boy_pick_left_2", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackRight1 = setup("/player/boy_pick_right_1", gamePanel.tileSize * 2, gamePanel.tileSize);
            attackRight2 = setup("/player/boy_pick_right_2", gamePanel.tileSize * 2, gamePanel.tileSize);
        }
    }

    public void getGuardImage() {

        guardUp = setup("/player/boy_guard_up", gamePanel.tileSize, gamePanel.tileSize);
        guardDown = setup("/player/boy_guard_down", gamePanel.tileSize, gamePanel.tileSize);
        guardLeft = setup("/player/boy_guard_left", gamePanel.tileSize, gamePanel.tileSize);
        guardRight = setup("/player/boy_guard_right", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void update() {

        // Knockback effect
        if (knockBack) {

            // Check collision
            collisionOn = false;
            gamePanel.collisionChecker.checkTile(this);
            gamePanel.collisionChecker.checkObject(this, true);
            gamePanel.collisionChecker.checkEntity(this, gamePanel.npc);
            gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);

            // Check interactive tile collision
            gamePanel.collisionChecker.checkEntity(this, gamePanel.interactiveTile);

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

                knockBackCounter++;

                if (knockBackCounter == 10) {

                    knockBackCounter = 0;
                    knockBack = false;
                    speed = defaultSpeed;
                }
            }
        }
        // Player attack
        else if (attacking) {
            attacking();
        }
        // Player guard
        else if (keyHandler.spacePressed) {
            guarding = true;
            guardCounter++;
        }
        // Player input
        else if (keyHandler.upPressed || keyHandler.downPressed ||
                keyHandler.leftPressed || keyHandler.rightPressed ||
                keyHandler.enterPressed) {

            // Update facing direction
            if      (keyHandler.upPressed)    direction = "up";
            else if (keyHandler.downPressed)  direction = "down";
            else if (keyHandler.leftPressed)  direction = "left";
            else if (keyHandler.rightPressed) direction = "right";

            // Check collision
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

            // Check interactive tile collision
            gamePanel.collisionChecker.checkEntity(this, gamePanel.interactiveTile);

            gamePanel.eventHandler.checkEvent();

            // Move player
            if (!collisionOn && !keyHandler.enterPressed) {
                switch (direction) {
                    case "up"    -> worldY -= speed;
                    case "down"  -> worldY += speed;
                    case "left"  -> worldX -= speed;
                    case "right" -> worldX += speed;
                }
            }

            // Attack
            if (keyHandler.enterPressed && !attackCancelled) {
                gamePanel.playSoundEffect(7);
                attacking = true;
                spriteCounter = 0;
            }

            attackCancelled = false;
            keyHandler.enterPressed = false;
            guarding = false;
            guardCounter = 0;

            // Movement animation
            spriteCounter++;

            if (spriteCounter > 12) {
                spriteNumber = (spriteNumber == 1) ? 2 : 1;
                spriteCounter = 0;
            }
        }
        // Idle animation
        else {
            standCounter++;

            if (standCounter == 20) {
                spriteNumber = 1;
                standCounter = 0;
            }

            guarding = false;
            guardCounter = 0;
        }

        // Shoot projectile
        if (gamePanel.keyHandler.shotKeyPressed && !projectile.alive
                && shotAvailableCounter == 30 && projectile.haveResource(this)) {

            // Set default coordinates, direction, and user
            projectile.set(worldX, worldY, direction, true, this);

            // Subtract the cost (Mana, etc.)
            projectile.subtractResource(this);

            // Check vacancy
            for (int i = 0; i < gamePanel.projectile[1].length; i++) {
                if (gamePanel.projectile[gamePanel.currentMap][i] == null) {
                    gamePanel.projectile[gamePanel.currentMap][i] = projectile;
                    break;
                }
            }

            shotAvailableCounter = 0;
            gamePanel.playSoundEffect(10);
        }

        // Invincibility timer
        if (invincible && ++invincibleCounter > 60) {
            invincible = false;
            transparent = false;
            invincibleCounter = 0;
        }

        if (shotAvailableCounter < 30)
            shotAvailableCounter++;

        if (offBalance) {
            offBalanceCounter++;
            if (offBalanceCounter > 60) {
                offBalance = false;
                offBalanceCounter = 0;
            }
        }

        if (life > maxLife)
            life = maxLife;

        if (mana > maxMana)
            mana = maxMana;

        if (!keyHandler.godModeOn && life <= 0) {
            gamePanel.gameState = GamePanel.GameState.gameOver;
            gamePanel.ui.commandNumber = -1;
            gamePanel.stopMusic();
            gamePanel.playSoundEffect(12);
        }
    }

    public void pickUpObject(int index) {

        if (index != 999) {

            // Pickup only items
            if (gamePanel.object[gamePanel.currentMap][index].type == Type.pickupOnly) {

                gamePanel.object[gamePanel.currentMap][index].use(this);
                gamePanel.object[gamePanel.currentMap][index] = null;

            // Obstacle
            } else if (gamePanel.object[gamePanel.currentMap][index].type == Type.obstacle) {

                if (keyHandler.enterPressed) {
                    attackCancelled = true;
                    gamePanel.object[gamePanel.currentMap][index].interact();
                }

            // Inventory items
            } else {

                String text;

                if (canObtainItem(gamePanel.object[gamePanel.currentMap][index])) {
                    gamePanel.playSoundEffect(1);
                    text = "Got a " + gamePanel.object[gamePanel.currentMap][index].name;
                } else {
                    text = "You cannot carry anymore!";
                }

                gamePanel.ui.addMessage(text);
                gamePanel.object[gamePanel.currentMap][index] = null;
            }
        }
    }

    public void interactNPC(int index) {

        if (index != 999) {

            // Play NPC dialogue
            if (keyHandler.enterPressed) {
                attackCancelled = true;
                gamePanel.npc[gamePanel.currentMap][index].speak();
            }

            gamePanel.npc[gamePanel.currentMap][index].move(direction);
        }
    }

    public void contactMonster(int index) {

        if (index != 999) {

            if (!invincible && !gamePanel.monster[gamePanel.currentMap][index].dying) {

                gamePanel.playSoundEffect(6);

                int damage = Math.max(1, gamePanel.monster[gamePanel.currentMap][index].attack - defense);
                life -= damage;

                invincible = true;
                transparent = true;
            }
        }
    }

    public void damageMonster(int index, Entity attacker, int attack, int knockBackPower) {

        if (index != 999) {

            if (!gamePanel.monster[gamePanel.currentMap][index].invincible) {

                gamePanel.playSoundEffect(5);

                if (knockBackPower > 0)
                    setKnockBack(gamePanel.monster[gamePanel.currentMap][index], attacker, knockBackPower);

                if (gamePanel.monster[gamePanel.currentMap][index].offBalance)
                    attack *= 5;

                int damage = Math.max(0, attack - gamePanel.monster[gamePanel.currentMap][index].defense);
                gamePanel.monster[gamePanel.currentMap][index].life -= damage;

                gamePanel.ui.addMessage(damage + " damage!");

                gamePanel.monster[gamePanel.currentMap][index].invincible = true;
                gamePanel.monster[gamePanel.currentMap][index].damageReaction();

                if (gamePanel.monster[gamePanel.currentMap][index].life <= 0) {

                    gamePanel.monster[gamePanel.currentMap][index].dying = true;
                    gamePanel.ui.addMessage("Killed the " + gamePanel.monster[gamePanel.currentMap][index].name + "!");

                    exp += gamePanel.monster[gamePanel.currentMap][index].exp;
                    gamePanel.ui.addMessage("Exp " + gamePanel.monster[gamePanel.currentMap][index].exp + "!");

                    checkLevelUp();
                }
            }
        }
    }

    public void damageInteractiveTile(int index) {

        if (index != 999 && gamePanel.interactiveTile[gamePanel.currentMap][index].destructible
                && gamePanel.interactiveTile[gamePanel.currentMap][index].isCorrectItem(this)
                && !gamePanel.interactiveTile[gamePanel.currentMap][index].invincible) {

            gamePanel.interactiveTile[gamePanel.currentMap][index].playSoundEffect();
            gamePanel.interactiveTile[gamePanel.currentMap][index].life--;
            gamePanel.interactiveTile[gamePanel.currentMap][index].invincible = true;

            generateParticle(gamePanel.interactiveTile[gamePanel.currentMap][index], gamePanel.interactiveTile[gamePanel.currentMap][index]);

            if (gamePanel.interactiveTile[gamePanel.currentMap][index].life <= 0) {

                gamePanel.interactiveTile[gamePanel.currentMap][index].checkDrop();
                gamePanel.interactiveTile[gamePanel.currentMap][index] = gamePanel.interactiveTile[gamePanel.currentMap][index].getDestroyedForm();
            }
        }
    }

    public void damageProjectile(int index) {

        if (index != 999) {

            Entity projectile = gamePanel.projectile[gamePanel.currentMap][index];
            projectile.alive = false;
            generateParticle(projectile, projectile);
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

            setDialogue();
            startDialogue(this, 0);
        }
    }

    public void selectItem() {

        int itemIndex = gamePanel.ui.getItemIndexOnSlot(gamePanel.ui.playerSlotColumn,  gamePanel.ui.playerSlotRow);

        if (itemIndex < inventory.size()) {

            Entity selectedItem = inventory.get(itemIndex);

            if (selectedItem.type == Type.sword || selectedItem.type == Type.axe || selectedItem.type == Type.pickaxe) {
                currentWeapon = selectedItem;
                attack = getAttack();
                getAttackImage();
            }
            else if (selectedItem.type == Type.shield) {
                currentShield = selectedItem;
                defense = getDefense();
            }
            else if (selectedItem.type == Type.light) {
                if (currentLight == selectedItem)
                    currentLight = null;
                else
                    currentLight = selectedItem;
                lightUpdated = true;
            }
            else if (selectedItem.type == Type.consumable) {
                if (selectedItem.use(this)) {
                    if (selectedItem.amount > 1)
                        selectedItem.amount--;
                    else
                        inventory.remove(itemIndex);
                }
            }
        }
    }

    public int searchItemInInventory(String itemName) {

        int itemIndex = 999;

        for (int i = 0; i < inventory.size(); i++) {

            if (inventory.get(i).name.equals(itemName)) {

                itemIndex = i;
                break;
            }
        }

        return itemIndex;
    }

    public boolean canObtainItem(Entity item) {

        boolean canObtain = false;

        Entity newItem = gamePanel.entityGenerator.getObject(item.name);

        // Check if stackable
        if (newItem.stackable) {

            int index = searchItemInInventory(newItem.name);

            if (index != 999) {

                inventory.get(index).amount++;
                canObtain = true;
            }
            // New item so need to check vacancy
            else {

                if (inventory.size() != maxInventorySize) {

                    inventory.add(newItem);
                    canObtain = true;
                }
            }
        }
        // Not stackable so check vacancy
        else {

            if (inventory.size() != maxInventorySize) {

                inventory.add(newItem);
                canObtain = true;
            }
        }

        return canObtain;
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
                if (guarding)
                    image = guardUp;
                break;

            case "down":
                if (!attacking) {
                    if (spriteNumber == 1) image = down1;
                    if (spriteNumber == 2) image = down2;
                } else {
                    if (spriteNumber == 1) image = attackDown1;
                    if (spriteNumber == 2) image = attackDown2;
                }
                if (guarding)
                    image = guardDown;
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
                if (guarding)
                    image = guardLeft;
                break;

            case "right":
                if (!attacking) {
                    if (spriteNumber == 1) image = right1;
                    if (spriteNumber == 2) image = right2;
                } else {
                    if (spriteNumber == 1) image = attackRight1;
                    if (spriteNumber == 2) image = attackRight2;
                }
                if (guarding)
                    image = guardRight;
                break;

            default:
                image = down1;
                break;
        }

        // Invincible visual effect
        if (transparent)
            changeAlpha(graphics2D, 0.4f);

        if (drawing)
            graphics2D.drawImage(image, tempScreenX, tempScreenY, null);

        // Reset alpha
        changeAlpha(graphics2D, 1f);
    }
}
