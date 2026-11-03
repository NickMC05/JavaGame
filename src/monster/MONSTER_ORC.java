package monster;

import entity.Entity;
import main.GamePanel;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;

import java.util.Random;

public class MONSTER_ORC extends Entity {

    GamePanel gamePanel;

    public MONSTER_ORC(GamePanel gamePanel) {

        super(gamePanel);

        this.gamePanel = gamePanel;

        type = Type.monster;
        name = "Orc";
        defaultSpeed = 1;
        speed = defaultSpeed;
        maxLife = 10;
        life = maxLife;
        attack = 8;
        defense = 2;
        exp = 10;
        knockBackPower = 5;

        solidArea.x = 4;
        solidArea.y = 4;
        solidArea.width = 40;
        solidArea.height = 44;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        attackArea.width = 48;
        attackArea.height = 48;
        motion1_duration = 30;
        motion2_duration = 65;

        getImage();
        getAttackImage();
    }

    public void getImage() {

        up1 = setup("/monster/orc_up_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/monster/orc_up_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/monster/orc_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/monster/orc_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/monster/orc_left_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/monster/orc_left_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/monster/orc_right_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/monster/orc_right_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void getAttackImage() {

        attackUp1 = setup("/monster/orc_attack_up_1", gamePanel.tileSize, gamePanel.tileSize * 2);
        attackUp2 = setup("/monster/orc_attack_up_2", gamePanel.tileSize, gamePanel.tileSize * 2);
        attackDown1 = setup("/monster/orc_attack_down_1", gamePanel.tileSize, gamePanel.tileSize * 2);
        attackDown2 = setup("/monster/orc_attack_down_2", gamePanel.tileSize, gamePanel.tileSize * 2);
        attackLeft1 = setup("/monster/orc_attack_left_1", gamePanel.tileSize * 2, gamePanel.tileSize);
        attackLeft2 = setup("/monster/orc_attack_left_2", gamePanel.tileSize * 2, gamePanel.tileSize);
        attackRight1 = setup("/monster/orc_attack_right_1", gamePanel.tileSize * 2, gamePanel.tileSize);
        attackRight2 = setup("/monster/orc_attack_right_2", gamePanel.tileSize * 2, gamePanel.tileSize);
    }

    public void setAction() {

        if (onPath) {

            // Check if it stops chasing
            checkStopChasingOrNot(gamePanel.player, 15, 100);

            // Search the direction to go
            searchPath(getGoalColumn(gamePanel.player), getGoalRow(gamePanel.player));
        }
        else {

            // Check if it starts chasing
            checkStartChasingOrNot(gamePanel.player, 5, 100);

            // Get a random direction
            getRandomDirection();
        }

        // Check if it attacks
        if (!attacking)
            checkAttackOrNot(30, gamePanel.tileSize * 4, gamePanel.tileSize);
    }

    public void damageReaction() {

        actionLockCounter = 0;
        onPath = true;
    }

    public void checkDrop() {

        // Cast a die
        int i = new Random().nextInt(5);

        // Set the monster drop
        switch (i) {
            case 0, 1 -> dropItem(new OBJECT_Coin_Bronze(gamePanel));
            case 2    -> dropItem(new OBJECT_Heart(gamePanel));
            case 3    -> dropItem(new OBJECT_ManaCrystal(gamePanel));
            // case 4    -> dropItem(new OBJ_Slime_Staff(gamePanel));
        }
    }
}
