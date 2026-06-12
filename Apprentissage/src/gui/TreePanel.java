package gui;

import data.Arbre;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TreePanel extends JPanel {
    private Arbre racine;
    private int niveauMax = 4; 

    public TreePanel(Arbre racine) {
        this.racine = racine;
        setPreferredSize(new Dimension(1200, 500));
        setBackground(Color.WHITE);
    }

    public void setRacine(Arbre racine) {
        this.racine = racine;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (racine != null) {
            dessinerNoeud(g, racine, getWidth() / 2, 50, getWidth() / 4, 0);
        }
    }

    private void dessinerNoeud(Graphics g, Arbre noeud, int x, int y, int offsetX, int niveau) {
        if (niveau > niveauMax) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(new Color(100, 180, 255));
        g2.fillOval(x - 25, y - 25, 50, 50);
        g2.setColor(Color.BLACK);
        g2.drawOval(x - 25, y - 25, 50, 50);

        String label = noeud.getEtat().getPiecesRestantes() + " / " + noeud.getValeur();
        g2.drawString(label, x - 20, y + 5);

        List<Arbre> enfants = noeud.getEnfants();
        int nb = enfants.size();
        int spacing = 120;

        for (int i = 0; i < nb; i++) {
            Arbre enfant = enfants.get(i);
            int childX = x - offsetX + i * (spacing);
            int childY = y + 100;

            g2.drawLine(x, y + 25, childX, childY - 25);

            dessinerNoeud(g, enfant, childX, childY, offsetX / 2, niveau + 1);
        }
    }
}