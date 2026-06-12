package data;

import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Représente une grille 2D où les entités évoluent.
 */
public class Grille {
    private int taille;
    protected Cellule[][] cellules;

    public Grille(int taille) {
        this.taille = taille;
        this.cellules = new Cellule[taille][taille];

        // Initialisation des cellules
        for (int x = 0; x < taille; x++) {
            for (int y = 0; y < taille; y++) {
                cellules[x][y] = new Cellule(x, y, false); 
            }
        }
    }

    public int getTaille() {
        return taille;
    }

    public Cellule getCellule(int x, int y) {
        if (x >= 0 && x < taille && y >= 0 && y < taille) {
            return cellules[x][y];
        }
        return null;
    }

    protected void setCellule(int x, int y, Cellule cellule) {
        cellules[x][y] = cellule;
    }
    public CelluleTerrain getCelluleTerrain(int x, int y) {
        if (x >= 0 && x < taille && y >= 0 && y < taille) {
            if (cellules[x][y] instanceof CelluleTerrain) {
                return (CelluleTerrain) cellules[x][y];
            }
        }
        return null;  // Retourne null si la cellule n'est pas de type CelluleTerrain
    }

    public void setObstacle(int x, int y, boolean obstacle) {
        if (x >= 0 && x < taille && y >= 0 && y < taille) {
            cellules[x][y].setObstacle(obstacle);
        }
    }

    public boolean estObstacle(int x, int y) {
        return cellules[x][y].estObstacle();
    }

    /**
     * Retourne la liste des voisins accessibles
     */
    public ArrayList<Cellule> getVoisins(Cellule cellule) {
        ArrayList<Cellule> voisins = new ArrayList<>();
        Coordonnee coord = cellule.getCoordonnee();
        int x = coord.getX();
        int y = coord.getY();

        // Définition des directions possibles (haut, bas, gauche, droite)
        int[][] directions = {
            {-1, 0}, // Haut
            {1, 0},  // Bas
            {0, -1}, // Gauche
            {0, 1}   // Droite
        };

        for (int[] dir : directions) {
            int newX = x + dir[0];
            int newY = y + dir[1];

            if (newX >= 0 && newX < taille && newY >= 0 && newY < taille) { 
                Cellule voisin = cellules[newX][newY];
                if (!voisin.estObstacle()) { 
                    voisins.add(voisin);
                }
            }
        }

        return voisins;
    }

    public boolean isValid(int x, int y) {
        return x >= 0 && x < taille && y >= 0 && y < taille;
    }

	public void dessiner(Graphics g) {
		// TODO Auto-generated method stub
		
	}
}
