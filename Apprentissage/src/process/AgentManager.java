package process;

import data.Personnage;
import java.awt.Graphics;
import java.util.*;

public class AgentManager {
    private ArrayList<Personnage> personnages;

    public AgentManager() {
        personnages = new ArrayList<>();
    }

    // Ajouter un personnage à la liste
    public void addPersonnage(Personnage p) {
        personnages.add(p);
    }
    
    public ArrayList<Personnage> getPersonnages() {
        return personnages;
    }

    // Méthode pour dessiner tous les personnages
    public void drawPersonnages(Graphics g) {
        for (Personnage p : personnages) {
            p.draw(g); 
        }
    }
    public void updatePersonnageImage(String name, String newImagePath) {
        for (Personnage p : personnages) {
            if (p.toString().contains("name='" + name + "'")) { 
                p.setImage(newImagePath);
                return;
            }
        }
        throw new IllegalArgumentException("Personnage avec le nom " + name + " non trouvé");
    }
}

