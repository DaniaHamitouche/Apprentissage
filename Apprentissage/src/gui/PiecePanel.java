package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

class PiecePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private int nbPieces;
    private BufferedImage pieceImage;

    public PiecePanel(int nbPieces) {
        this.nbPieces = nbPieces;
        loadPieceImage();
        updatePreferredSize();
    }

    private void loadPieceImage() {
        try {
            java.net.URL imageURL = getClass().getResource("/images/piece.png");
            System.out.println("Chemin de la ressource : " + imageURL);
            if (imageURL == null) {
                System.err.println("Erreur : /images/piece.png introuvable dans le classpath.");
                pieceImage = null;
            } else {
                pieceImage = ImageIO.read(imageURL);
                System.out.println("Image piece.png chargée avec succès.");
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement de piece.png : " + e.getMessage());
            pieceImage = null;
        }
    }

    public void setNbPieces(int nbPieces) {
        this.nbPieces = nbPieces;
        updatePreferredSize();
        repaint();
    }

    private void updatePreferredSize() {
        int pieceSize = 40;
        int piecesPerRow = 20;
        int rowSpacing = pieceSize + 10;
        int rows = (int) Math.ceil((double) nbPieces / piecesPerRow);
        int width = piecesPerRow * (pieceSize + 5); 
        int height = rows * rowSpacing + 20;
        setPreferredSize(new Dimension(width, height));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int pieceSize = 40;
        int piecesPerRow = 20;
        int scaledSize = 20;
        int rowSpacing = pieceSize + 10;

        int rows = (int) Math.ceil((double) nbPieces / piecesPerRow);
        int cols = Math.min(nbPieces, piecesPerRow);

        // Calcul de la largeur et hauteur totale occupées par les pièces
        int totalWidth = cols * (scaledSize + 5) - 5;
        int totalHeight = rows * rowSpacing - (rowSpacing - scaledSize);

        // Calcul du point de départ pour centrer
        int startX = (getWidth() - totalWidth) / 2;
        int startY = (getHeight() - totalHeight) / 2;

        if (pieceImage == null) {
            g.setColor(Color.BLUE);
            for (int i = 0; i < nbPieces; i++) {
                int row = i / piecesPerRow;
                int col = i % piecesPerRow;
                int x = startX + col * (scaledSize + 5);
                int y = startY + row * rowSpacing;
                g.fillOval(x, y, scaledSize, scaledSize);
            }
            return;
        }

        for (int i = 0; i < nbPieces; i++) {
            int row = i / piecesPerRow;
            int col = i % piecesPerRow;
            int x = startX + col * (scaledSize + 5);
            int y = startY + row * rowSpacing;
            g.drawImage(pieceImage, x, y, scaledSize, scaledSize, null);
        }
    }

}