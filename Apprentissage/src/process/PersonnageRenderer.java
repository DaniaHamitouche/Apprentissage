package process;

import data.Cellule;
import data.Coordonnee;
import data.Grille;
import data.Personnage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PersonnageRenderer {
    private AgentManager agentManager;
    private Grille grille; 
    private String imagePath;
    private int imageSize; 

    public PersonnageRenderer(int grilleSize, String imagePath, int imageSize) {
        this.agentManager = new AgentManager();
        this.grille = new Grille(grilleSize);
        this.imagePath = imagePath;
        this.imageSize = imageSize;
    }

    // Ajouter un Personnage à une position donnée
    public Personnage addPersonnage(String name, int x, int y) {
        Cellule position = grille.getCellule(x, y);
        Personnage personnage = new Personnage(name, position, grille, imagePath);
        agentManager.addPersonnage(personnage);
        return personnage;
    }

    // Mettre à jour la position d'un Personnage
    public void updatePersonnagePosition(Personnage personnage, int x, int y) {
        personnage.setPosition(new Coordonnee(x, y));
    }

    // Supprimer un Personnage
    public void removePersonnage(Personnage personnage) {
        agentManager.getPersonnages().remove(personnage);
    }

    // Dessiner tous les Personnages
    public void drawPersonnages(Graphics g, int scaleFactor) {
        for (Personnage p : agentManager.getPersonnages()) {
            int pixelX = p.getX() * scaleFactor;
            int pixelY = p.getY() * scaleFactor;
            Image img = p.getImage();
            if (img != null) {
                g.drawImage(img, pixelX, pixelY, imageSize, imageSize, null);
            } else {
                g.setColor(Color.RED);
                g.fillRect(pixelX, pixelY, imageSize, imageSize);
            }
        }
    }

    // Obtenir la liste des Personnages
    public ArrayList<Personnage> getPersonnages() {
        return agentManager.getPersonnages();
    }

    // Réinitialiser avec un nouveau nombre de Personnages
    public void resetPersonnages(int count, int startX, int startY) {
        agentManager = new AgentManager();
        for (int i = 0; i < count; i++) {
            addPersonnage("Personnage" + i, startX + (i % 10), startY + (i / 10));
        }
    }
}