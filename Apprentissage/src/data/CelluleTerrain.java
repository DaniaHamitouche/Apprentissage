package data;

import java.awt.Color;

public class CelluleTerrain extends Cellule {
    private TerrainType terrain;
    private boolean isStart;
    private boolean isEnd;
    private boolean isObstacle;
    private double reward; 

    public CelluleTerrain(int x, int y, boolean isObstacle, TerrainType terrain) {
        super(x, y, isObstacle);
        this.terrain = terrain;
        this.isStart = false;
        this.isEnd = false;
        this.isObstacle = isObstacle;
        this.reward = 0.0; 
    }

    public TerrainType getTerrain() {
        return terrain;
    }

    public void setTerrain(TerrainType terrain) {
        this.terrain = terrain;
    }

    public boolean isStart() {
        return isStart;
    }

    public void setStart(boolean isStart) {
        this.isStart = isStart;
    }

    public boolean isEnd() {
        return isEnd;
    }

    public void setEnd(boolean isEnd) {
        this.isEnd = isEnd;
    }

    public boolean isObstacle() {
        return isObstacle;
    }

    public void setObstacle(boolean isObstacle) {
        this.isObstacle = isObstacle;
    }

    public double getCout() {
        if (isObstacle()) {
            return Double.MAX_VALUE; // Une pénalité très élevée pour les obstacles
        }
        return terrain.getReward();
    }


    public boolean estObstacle() {
        return isObstacle;
    }

    public double getReward() {
        return reward;
    }

    public void setReward(double reward) {
        this.reward = reward;
    }

    public boolean hasReward() {
        return reward > 0;
    }
}
