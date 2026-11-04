package monster;

import data.Progress;
import entity.Entity;
import main.GamePanel;
import object.obstacle.OBJECT_Door_Iron;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;

import java.util.Random;

public class MONSTER_SkeletonLord extends Entity {

    GamePanel gamePanel;
    public static final String monsterName = "Skeleton Lord";

    public MONSTER_SkeletonLord(GamePanel gamePanel) {

        super(gamePanel);

        this.gamePanel = gamePanel;

        type = Type.monster;
        boss = true;
        name = monsterName;
        defaultSpeed = 1;
        speed = defaultSpeed;
        maxLife = 50;
        life = maxLife;
        attack = 10;
        defense = 2;
        exp = 50;
        knockBackPower = 5;
        sleep = true;

        int size = gamePanel.tileSize * 5;
        solidArea.x = 64;
        solidArea.y = 64;
        solidArea.width = size - 64 * 2;
        solidArea.height = size - 64;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        attackArea.width = 170;
        attackArea.height = 170;
        motion1_duration = 25;
        motion2_duration = 50;

        getImage();
        getAttackImage();
        setDialogue();
    }

    public void getImage() {

        int monsterSize = 5;

        if (!inRage) {

            up1 = setup("/monster/skeletonlord_up_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            up2 = setup("/monster/skeletonlord_up_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            down1 = setup("/monster/skeletonlord_down_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            down2 = setup("/monster/skeletonlord_down_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            left1 = setup("/monster/skeletonlord_left_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            left2 = setup("/monster/skeletonlord_left_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            right1 = setup("/monster/skeletonlord_right_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            right2 = setup("/monster/skeletonlord_right_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
        }
        else {

            up1 = setup("/monster/skeletonlord_phase2_up_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            up2 = setup("/monster/skeletonlord_phase2_up_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            down1 = setup("/monster/skeletonlord_phase2_down_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            down2 = setup("/monster/skeletonlord_phase2_down_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            left1 = setup("/monster/skeletonlord_phase2_left_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            left2 = setup("/monster/skeletonlord_phase2_left_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            right1 = setup("/monster/skeletonlord_phase2_right_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
            right2 = setup("/monster/skeletonlord_phase2_right_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize);
        }
    }

    public void getAttackImage() {

        int monsterSize = 5;

        if (!inRage) {

            attackUp1 = setup("/monster/skeletonlord_attack_up_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackUp2 = setup("/monster/skeletonlord_attack_up_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackDown1 = setup("/monster/skeletonlord_attack_down_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackDown2 = setup("/monster/skeletonlord_attack_down_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackLeft1 = setup("/monster/skeletonlord_attack_left_1", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
            attackLeft2 = setup("/monster/skeletonlord_attack_left_2", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
            attackRight1 = setup("/monster/skeletonlord_attack_right_1", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
            attackRight2 = setup("/monster/skeletonlord_attack_right_2", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
        }
        else {

            attackUp1 = setup("/monster/skeletonlord_phase2_attack_up_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackUp2 = setup("/monster/skeletonlord_phase2_attack_up_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackDown1 = setup("/monster/skeletonlord_phase2_attack_down_1", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackDown2 = setup("/monster/skeletonlord_phase2_attack_down_2", gamePanel.tileSize * monsterSize, gamePanel.tileSize * monsterSize * 2);
            attackLeft1 = setup("/monster/skeletonlord_phase2_attack_left_1", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
            attackLeft2 = setup("/monster/skeletonlord_phase2_attack_left_2", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
            attackRight1 = setup("/monster/skeletonlord_phase2_attack_right_1", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
            attackRight2 = setup("/monster/skeletonlord_phase2_attack_right_2", gamePanel.tileSize * monsterSize * 2, gamePanel.tileSize * monsterSize);
        }
    }

    public void setDialogue() {

        dialogues[0][0] = "No one can steal my treasure!";
        dialogues[0][1] = "You will die here!";
        dialogues[0][2] = "WELCOME TO YOUR DOOM!";
    }

    public void setAction() {

        if (!inRage && life < maxLife / 2) {

            inRage = true;
            getImage();
            getAttackImage();
            defaultSpeed++;
            speed = defaultSpeed;
            attack += 5;
        }

        if (getTileDistance(gamePanel.player) < 10)
            moveTowardPlayer(60);
        else
            getRandomDirection(120);

        // Check if it attacks
        if (!attacking)
            checkAttackOrNot(60, gamePanel.tileSize * 7, gamePanel.tileSize * 5);
    }

    public void damageReaction() { actionLockCounter = 0; }

    public void checkDrop() {

        gamePanel.bossBattleOn = false;
        Progress.skeletonLordDefeated = true;

        // Restore the previous music
        gamePanel.stopMusic();
        gamePanel.playSoundEffect(19);

        // Remove the iron doors
        for (int i = 0; i < gamePanel.object[1].length; i++) {

            if (gamePanel.object[gamePanel.currentMap][i] != null &&
                    gamePanel.object[gamePanel.currentMap][i].name.equals(OBJECT_Door_Iron.objectName)) {

                gamePanel.playSoundEffect(21);
                gamePanel.object[gamePanel.currentMap][i] = null;
            }
        }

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
