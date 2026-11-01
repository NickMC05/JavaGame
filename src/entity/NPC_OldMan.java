package entity;

import main.GamePanel;

import java.util.Random;

public class NPC_OldMan extends Entity {

    public NPC_OldMan(GamePanel gamePanel) {

        super(gamePanel);

        speed = 1;
        direction = "down";

        solidArea.x = 11;
        solidArea.y = 21;
        solidArea.width = 26;
        solidArea.height = 21;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
        setDialogue();
    }

    public void getImage() {

        up1 = setup("/npc/oldman_up_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/npc/oldman_up_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/npc/oldman_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/npc/oldman_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/npc/oldman_left_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/npc/oldman_left_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/npc/oldman_right_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/npc/oldman_right_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void setDialogue() {

        dialogues[0] = "Hi bro.";
        dialogues[1] = "Our life is\nno correct.";
        dialogues[2] = "GIVE UP!";
    }

    public void setAction() {

        if (onPath) {

            int goalColumn = (gamePanel.player.worldX + gamePanel.player.solidArea.x) / gamePanel.tileSize;
            int goalRow = (gamePanel.player.worldY + gamePanel.player.solidArea.y) / gamePanel.tileSize;

            searchPath(goalColumn, goalRow);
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

    public void speak() {

        super.speak();

        onPath = true;
    }
}
