package entity;

import main.GamePanel;
import object.obstacle.OBJECT_Door_Iron;
import tile_interactive.INTERACTIVETILE_MetalPlate;
import tile_interactive.InteractiveTile;

import java.util.ArrayList;
import java.util.Random;

public class NPC_BigRock extends Entity {

    public static final String npcName = "Big Rock";

    public NPC_BigRock(GamePanel gamePanel) {

        super(gamePanel);

        name = npcName;
        speed = 4;
        direction = "down";

        dialogueSet = 1;

        solidArea.x = 2;
        solidArea.y = 6;
        solidArea.width = 44;
        solidArea.height = 40;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
        setDialogue();
    }

    public void getImage() {

        up1 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/npc/bigrock", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void setDialogue() {

        dialogues[0][0] = "It's a giant rock.";
    }

    public void update() {}

    public void speak() {

        facePlayer();
        startDialogue(this, dialogueSet);

        dialogueSet++;
        if (dialogues[dialogueSet][0] == null)
            dialogueSet = 0;
    }

    public void move(String direction) {

        this.direction = direction;

        checkCollision();

        if (!collisionOn) {

            switch (this.direction) {

                case "up"    -> worldY -= speed;
                case "down"  -> worldY += speed;
                case "left"  -> worldX -= speed;
                case "right" -> worldX += speed;
            }
        }

        detectPlate();
    }
    public void detectPlate() {

        ArrayList<InteractiveTile> plateList = new ArrayList<>();
        ArrayList<Entity> rockList = new ArrayList<>();

        // Create a plate list
        for (int i = 0; i < gamePanel.interactiveTile[1].length; i++) {

            if (gamePanel.interactiveTile[gamePanel.currentMap][i] != null &&
                    gamePanel.interactiveTile[gamePanel.currentMap][i].name != null &&
                    gamePanel.interactiveTile[gamePanel.currentMap][i].name.equals(INTERACTIVETILE_MetalPlate.interactiveTileName)) {

                plateList.add(gamePanel.interactiveTile[gamePanel.currentMap][i]);
            }
        }

        // Create a rock list
        for (int i = 0; i < gamePanel.npc[1].length; i++) {

            if (gamePanel.npc[gamePanel.currentMap][i] != null &&
                    gamePanel.npc[gamePanel.currentMap][i].name.equals(NPC_BigRock.npcName)) {

                rockList.add(gamePanel.npc[gamePanel.currentMap][i]);
            }
        }

        int count = 0;

        // Scan the plate list
        for (int i = 0; i < plateList.size(); i++) {

            int xDistance = Math.abs(worldX - plateList.get(i).worldX);
            int yDistance = Math.abs(worldY - plateList.get(i).worldY);
            int distance = Math.max(xDistance, yDistance);

            if (distance < 8) {

                if (linkedEntity == null) {

                    linkedEntity = plateList.get(i);
                    gamePanel.playSoundEffect(3);
                }
            }
            else {

                if (linkedEntity == plateList.get(i))
                    linkedEntity = null;
            }
        }

        // Scan the rock list
        for (int i = 0; i < rockList.size(); i++) {

            // Count the rock on the plate
            if (rockList.get(i).linkedEntity != null)
                count++;
        }

        // If all the rocks are on the plates, the iron door opens
        if (count == rockList.size()) {

            for (int i = 0; i < gamePanel.object[1].length; i++) {

                if (gamePanel.object[gamePanel.currentMap][i] != null &&
                        gamePanel.object[gamePanel.currentMap][i].name.equals(OBJECT_Door_Iron.objectName)) {

                    gamePanel.object[gamePanel.currentMap][i] = null;
                    gamePanel.playSoundEffect(21);
                }
            }
        }
    }
}
