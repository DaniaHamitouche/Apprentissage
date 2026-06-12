package data;

import java.awt.Color;
import java.util.*;

public enum TerrainType {
    PLAIN(1.0, new Color(200, 255, 200)),      // Plaine : vert clair
    FOREST(0.5, new Color(34, 139, 34)),       // Forêt : vert foncé
    MOUNTAIN(-1.0, new Color(139, 69, 19)),    // Montagne : marron
    LAKE(-5.0, new Color(70, 130, 180)),       // Lac : bleu
    WALL(Double.NEGATIVE_INFINITY, Color.BLACK); // Mur/obstacle : noir

    private final double reward;
    private final Color color;

    TerrainType(double reward, Color color) {
        this.reward = reward;
        this.color = color;
    }
    public static TerrainType getRandom() {
        TerrainType[] values = TerrainType.values();
        Random rand = new Random();
        return values[rand.nextInt(values.length)];
    }
    public double getReward() {
        return reward;
    }

    public Color getColor() {
        return color;
    }
}