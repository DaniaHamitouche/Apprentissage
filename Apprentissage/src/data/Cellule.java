package data;

import java.awt.Color;

public class Cellule {
    private Coordonnee coordonnee; 
    private boolean obstacle;
    private double cout;
    private Color couleur; 

    public Cellule(int x, int y, boolean obstacle, double cout) {
        this.coordonnee = new Coordonnee(x, y);
        this.obstacle = obstacle;
        this.cout = cout;
        this.couleur = Color.WHITE; 
    }

    public Cellule(int x, int y, boolean obstacle) {
        this(x, y, obstacle, 1.0); // par défaut : plaine = 1.0
    }
    
    public Color getCouleur() {
        return couleur;
    }

    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }
    public Coordonnee getCoordonnee() {
        return coordonnee;
    }

    public void setCoordonnee(Coordonnee coordonnee) {
        this.coordonnee = coordonnee;
    }

    public boolean estObstacle() {
        return obstacle;
    }

    public void setObstacle(boolean obstacle) {
        this.obstacle = obstacle;
    }

    public double getCout() {
        return cout;
    }

    public void setCout(double cout) {
        this.cout = cout;
    }
    

    @Override
    public String toString() {
        return "CelluleTerrain{" +
                "coordonnee=" + getCoordonnee() +
                ", obstacle=" + estObstacle() +
                ", cout=" + getCout() +
                ", couleur=" + couleur +
                '}';
    }

	public void setTerrain(TerrainType terrain) {
		// TODO Auto-generated method stub
		
	}


}