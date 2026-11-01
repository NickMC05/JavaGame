package monster;

import entity.Entity;
import main.GamePanel;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;
import object.projectiles.OBJECT_Rock;

import java.util.Random;

public class MONSTER_GreenSlime extends Entity {

    GamePanel gamePanel;

    public MONSTER_GreenSlime(GamePanel gamePanel) {

        super(gamePanel);

        this.gamePanel = gamePanel;

        type = Type.monster;
        name = "Green Slime";
        defaultSpeed = 1;
        speed = defaultSpeed;
        maxLife = 4;
        life = maxLife;
        attack = 5;
        defense = 0;
        exp = 3;
        projectile = new OBJECT_Rock(gamePanel);

        solidArea.x = 3;
        solidArea.y = 18;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }

    public void getImage() {

        up1 = setup("/monster/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/monster/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/monster/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/monster/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/monster/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/monster/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/monster/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/monster/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void update() {

        super.update();

        int xDistance = Math.abs(worldX - gamePanel.player.worldX);
        int yDistance = Math.abs(worldY - gamePanel.player.worldY);
        int tileDistance = (xDistance + yDistance) / gamePanel.tileSize;

        // Decide whether to chase player or not
        if (!onPath && tileDistance < 5) {
            int i = new Random().nextInt(2);
            switch (i) {
                case 0 -> onPath = false;
                case 1 -> onPath = true;
            }
        }

        // Stop chasing if player is too far
        if (onPath && tileDistance > 20)
            onPath = false;
    }

    public void setAction() {

        if (onPath) {

            int goalColumn = (gamePanel.player.worldX + gamePanel.player.solidArea.x) / gamePanel.tileSize;
            int goalRow = (gamePanel.player.worldY + gamePanel.player.solidArea.y) / gamePanel.tileSize;

            searchPath(goalColumn, goalRow);

            // Shoot projectile
            int i = new Random().nextInt(100) + 1;
            if (i > 98 && !projectile.alive && shotAvailableCounter == 30) {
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
        else {

            // Random move
            actionLockCounter++;
            if (actionLockCounter == 120) {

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
    }

    public void damageReaction() {

        actionLockCounter = 0;
        onPath = true;
    }

    public void checkDrop() {

        // Cast a die
        int i = new Random().nextInt(4);

        // Set the monster drop
        switch (i) {
            case 0, 1 -> dropItem(new OBJECT_Coin_Bronze(gamePanel));
            case 2    -> dropItem(new OBJECT_Heart(gamePanel));
            case 3    -> dropItem(new OBJECT_ManaCrystal(gamePanel));
        }
    }
}
