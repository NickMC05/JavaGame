package ai;

import main.GamePanel;

import java.util.ArrayList;

public class PathFinder {

    GamePanel gamePanel;
    Node[][] node;
    ArrayList<Node> openList = new ArrayList<>();
    public ArrayList<Node> pathList = new ArrayList<>();
    Node startNode, goalNode, currentNode;
    boolean goalReached = false;
    int step = 0;

    public PathFinder(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
        instantiateNodes();
    }

    public void instantiateNodes() {

        node = new Node[gamePanel.maxWorldColumns][gamePanel.maxWorldRows];

        int column = 0;
        int row = 0;

        while (column < gamePanel.maxWorldColumns && row < gamePanel.maxWorldRows) {

            node[column][row] = new Node(column, row);

            column++;

            if (column == gamePanel.maxWorldColumns) {

                column = 0;
                row++;
            }
        }
    }

    public void resetNodes() {

        int column = 0;
        int row = 0;

        while (column < gamePanel.maxWorldColumns && row < gamePanel.maxWorldRows) {

            // Reset open, checked and solid state
            node[column][row].open = false;
            node[column][row].checked = false;
            node[column][row].solid = false;

            column++;

            if (column == gamePanel.maxWorldColumns) {

                column = 0;
                row++;
            }
        }

        // Reset other settings
        openList.clear();
        pathList.clear();
        goalReached = false;
        step = 0;
    }

    public void setNodes(int startColumn, int startRow, int goalColumn, int goalRow) {

        resetNodes();

        // Set start and goal node
        startNode = node[startColumn][startRow];
        currentNode = startNode;
        goalNode = node[goalColumn][goalRow];
        openList.add(currentNode);

        int column = 0;
        int row = 0;

        while (column < gamePanel.maxWorldColumns && row < gamePanel.maxWorldRows) {

            // Set solid node

            // Check tiles
            int tileNum = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][column][row];
            if (gamePanel.tileManager.tile[tileNum].collision)
                node[column][row].solid = true;

            // Check interactive tiles
            for (int i = 0; i < gamePanel.interactiveTile[1].length; i++) {
                if (gamePanel.interactiveTile[gamePanel.currentMap][i] != null &&
                        gamePanel.interactiveTile[gamePanel.currentMap][i].destructible) {
                    int interactiveTileColumn = gamePanel.interactiveTile[gamePanel.currentMap][i].worldX / gamePanel.tileSize;
                    int interactiveTileRow = gamePanel.interactiveTile[gamePanel.currentMap][i].worldY / gamePanel.tileSize;
                    node[interactiveTileColumn][interactiveTileRow].solid = true;
                }
            }

            // Set cost
            getCost(node[column][row]);

            column++;

            if (column == gamePanel.maxWorldColumns) {

                column = 0;
                row++;
            }
        }
    }

    public void getCost(Node node) {

        // G cost
        int xDistance = Math.abs(node.column - startNode.column);
        int yDistance = Math.abs(node.row - startNode.row);
        node.gCost = xDistance + yDistance;

        // H cost
        xDistance = Math.abs(node.column - goalNode.column);
        yDistance = Math.abs(node.row - goalNode.row);
        node.hCost = xDistance + yDistance;

        // F cost
        node.fCost = node.gCost + node.hCost;
    }

    public boolean search() {

        while (!goalReached && step < 500) {

            int column = currentNode.column;
            int row = currentNode.row;

            // Check the current node
            currentNode.checked = true;
            openList.remove(currentNode);

            // Open the up node
            if (row - 1 >= 0)
                openNode(node[column][row - 1]);

            // Open the down node
            if (row + 1 < gamePanel.maxWorldRows)
                openNode(node[column][row + 1]);

            // Open the left node
            if (column - 1 >= 0)
                openNode(node[column - 1][row]);

            // Open the right node
            if (column + 1 < gamePanel.maxWorldColumns)
                openNode(node[column + 1][row]);

            // Find the best node
            int bestNodeIndex = 0;
            int bestNodefCost = 999;

            for (int i = 0; i < openList.size(); i++) {

                // Check if this node's F cost is better
                if (openList.get(i).fCost < bestNodefCost) {

                    bestNodeIndex = i;
                    bestNodefCost = openList.get(i).fCost;
                }

                // If F cost is equal, check the G cost
                else if (openList.get(i).fCost == bestNodefCost) {

                    if (openList.get(i).gCost < openList.get(bestNodeIndex).gCost)
                        bestNodeIndex = i;
                }
            }

            // If there's no node in the openList, end the loop
            if (openList.size() == 0)
                break;

            // After the loop, openList[bestNodeIndex] is the next step (= currentNode)
            currentNode = openList.get(bestNodeIndex);

            if (currentNode == goalNode) {

                goalReached = true;
                trackThePath();
            }

            step++;
        }

        return goalReached;
    }

    public void openNode(Node node) {

        if (!node.open && !node.checked && !node.solid) {

            node.open = true;
            node.parent = currentNode;
            openList.add(node);
        }
    }

    public void trackThePath() {

        Node current = goalNode;

        while (current != startNode) {

            pathList.add(0, current);
            current = current.parent;
        }
    }
}
