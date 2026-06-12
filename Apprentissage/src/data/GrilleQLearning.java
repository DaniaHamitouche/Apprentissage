package data;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Représente une grille 2D pour Q-Learning avec des cellules de type CelluleTerrain.
 */
public class GrilleQLearning extends Grille {

    public GrilleQLearning(int taille) {
        super(taille);
        initQLearning();
    }

    // Méthode d'initialisation spécifique pour Q-Learning
    private void initQLearning() {
        for (int i = 0; i < getTaille(); i++) {
            for (int j = 0; j < getTaille(); j++) {
                CelluleTerrain celluleTerrain = new CelluleTerrain(i, j, false, TerrainType.PLAIN);
                // Remplacer la cellule dans la grille
                cellules[i][j] = celluleTerrain;
            }
        }
    }


    protected void setCellule(int x, int y, Cellule cellule) {
        if (isValid(x, y)) {
            cellules[x][y] = cellule;
        }
    }

    @Override
    public Cellule getCellule(int x, int y) {
        if (isValid(x, y)) {
            return cellules[x][y];
        }
        return null;
    }


    public CelluleTerrain getCelluleTerrain(int x, int y) {
        Cellule cellule = getCellule(x, y);
        if (cellule instanceof CelluleTerrain) {
            return (CelluleTerrain) cellule;
        }
        return null;
    }


    public ArrayList<Cellule> getVoisinsQLearning(int x, int y) {
        ArrayList<Cellule> voisins = new ArrayList<>();
        for (Cellule voisin : getVoisins(getCellule(x, y))) {
            if (voisin instanceof CelluleTerrain && !((CelluleTerrain) voisin).estObstacle()) {
                voisins.add(voisin);
            }
        }
        return voisins;
    }


    @Override
    public void setObstacle(int x, int y, boolean obstacle) {
        CelluleTerrain cellule = getCelluleTerrain(x, y);
        if (cellule != null) {
            cellule.setObstacle(obstacle);
        }
    }


    public void dessinerGrilleQLearning(Graphics g, int cellSize) {
        for (int x = 0; x < getTaille(); x++) {
            for (int y = 0; y < getTaille(); y++) {
                CelluleTerrain cellule = getCelluleTerrain(x, y);
                if (cellule != null) {
                    if (cellule.estObstacle()) {
                        g.setColor(Color.BLACK); 
                    } else {
                        g.setColor(cellule.getTerrain().getColor()); 
                    }
                    g.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);
                }
            }
        }
    }
}