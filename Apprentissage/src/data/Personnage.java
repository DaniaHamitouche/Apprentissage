package data;

import java.awt.*;

import javax.swing.ImageIcon;

public class Personnage {
    private final String name;
    private Cellule position;
    private final Grille grille;
    private Image image; 

    public Personnage(String name, Cellule position, Grille grille, String imagePath) {
        if (name == null || position == null || grille == null || imagePath == null) {
            throw new IllegalArgumentException("Name, position, grid, or imagePath cannot be null");
        }
        if (!grille.isValid(position.getCoordonnee().getX(), position.getCoordonnee().getY())) {
            throw new IllegalArgumentException("Invalid initial position: " + position.getCoordonnee());
        }
        if (grille.estObstacle(position.getCoordonnee().getX(), position.getCoordonnee().getY())) {
            throw new IllegalArgumentException("Initial position is an obstacle: " + position.getCoordonnee());
        }
        this.name = name;
        this.position = position;
        this.grille = grille;
        this.image = new ImageIcon(imagePath).getImage();
    }
    
    public String getName() {
        return name;
    }

    public void setPosition(Coordonnee coordonnee) {
        if (coordonnee == null) {
            throw new IllegalArgumentException("Coordinate cannot be null");
        }
        int x = coordonnee.getX();
        int y = coordonnee.getY();
        if (!grille.isValid(x, y)) {
            throw new IllegalArgumentException("Invalid position: (" + x + ", " + y + ")");
        }
        if (grille.estObstacle(x, y)) {
            throw new IllegalArgumentException("Position is an obstacle: (" + x + ", " + y + ")");
        }
        this.position = grille.getCellule(x, y);
    }

    public Cellule getPosition() {
        return position;
    }
    
    public Image getImage() {
        return image;
    }

    public void draw(Graphics g) {
        g.drawImage(image, position.getCoordonnee().getX(), position.getCoordonnee().getY(), null);
    }

    public int getX() {
        if (position == null || position.getCoordonnee() == null) {
            throw new IllegalStateException("Position or coordinates are null");
        }
        return position.getCoordonnee().getX();
    }

    public int getY() {
        if (position == null || position.getCoordonnee() == null) {
            throw new IllegalStateException("Position or coordinates are null");
        }
        return position.getCoordonnee().getY();
    }

    public Coordonnee getCoordonnee() {
        return new Coordonnee(position.getCoordonnee().getX(), position.getCoordonnee().getY());
    }
    
    public void setImage(String imagePath) {
        if (imagePath == null) {
            throw new IllegalArgumentException("imagePath cannot be null");
        }
        this.image = new ImageIcon(imagePath).getImage();
    }

    @Override
    public String toString() {
        return "Personnage{" +
               "name='" + name + '\'' +
               ", position=(" + getX() + "," + getY() + ")" +
               '}';
    }
}