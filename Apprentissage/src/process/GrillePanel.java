package process;

import data.Grille;
import javax.swing.*;
import java.awt.*;

public class GrillePanel extends JPanel {
    private Grille grille;

    public GrillePanel(Grille grille) {
        this.grille = grille;
        setLayout(new GridLayout(grille.getTaille(), grille.getTaille()));
    }

    public void setCouleurCellule(int x, int y, Color couleur) {
        int index = x * grille.getTaille() + y;
        Component cell = getComponent(index);
        if (cell instanceof JPanel) {
            ((JPanel) cell).setBackground(couleur);
        }
    }
}