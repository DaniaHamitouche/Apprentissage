package gui;

import core.QLearning;
import core.*;
import data.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import process.*;

public class QLearningGUI extends JFrame implements Runnable, Logger {

    private static final long serialVersionUID = 1L;
    private GrilleQLearning grille;
    private Personnage personnage;
    private Coordonnee objectif;
    private GrillePanel grillePanel;
    private JTextArea logArea;
    private JButton lancerButton;
    private QLearning qLearning;
    private boolean stop = true;
    private Thread animationThread;
    private JLabel coutLabel;
    private JButton applyPointsButton, applyObstaclesButton, applyTerrainButton;
    private JTextField startXField, startYField, goalXField, goalYField, obstacleCoordsField, terrainCoordsField;
    private JComboBox<TerrainType> terrainTypeCombo;
    private JRadioButton randomObstaclesButton, manualObstaclesButton;
    private JPanel parametersPanel, buttonPanel;
    private JScrollPane scrollPane;
    private double totalCost = 0;
    private Logger logger;
    private static final int CELL_SIZE = 50;
    private static final int GRID_SIZE = 6; 

    public QLearningGUI() {
        super("QLearning - Navigation avec Terrains");
        initUI();
        try {
            java.net.URL faviconUrl = getClass().getResource("/images/favicon1.png");
            System.out.println("URL de la favicon : " + faviconUrl);
            if (faviconUrl != null) {
                ImageIcon favicon = new ImageIcon(faviconUrl);
                if (favicon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                    setIconImage(favicon.getImage()); 
                    System.out.println("Favicon Main chargée avec succès");
                } else {
                    System.out.println("Échec du chargement de la favicon : image corrompue");
                }
            } else {
                System.out.println("Favicon introuvable ");
            }
        } catch (Exception e) {
            System.out.println("Erreur favicon Main : " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(800, 700));
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("QLearning - Navigation avec Terrains", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 25, 112));
        title.setBackground(new Color(173, 216, 230));
        title.setOpaque(true);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        parametersPanel = new JPanel();
        parametersPanel.setLayout(new BoxLayout(parametersPanel, BoxLayout.Y_AXIS));
        parametersPanel.setBackground(new Color(240, 248, 255));
        parametersPanel.setBorder(BorderFactory.createTitledBorder("PARAMETRES"));
        parametersPanel.setPreferredSize(new Dimension(250, getHeight())); 

        // Panel pour points de départ et d'arrivée
        JPanel pointsPanel = new JPanel(new GridLayout(2, 5, 5, 5));
        pointsPanel.setBackground(parametersPanel.getBackground());
        JLabel startXLabel = new JLabel("X Départ :");
        startXField = new JTextField("0", 3);
        JLabel startYLabel = new JLabel("Y Départ :");
        startYField = new JTextField("0", 3);
        JLabel goalXLabel = new JLabel("X Arrivée :");
        goalXField = new JTextField("5", 3);
        JLabel goalYLabel = new JLabel("Y Arrivée :");
        goalYField = new JTextField("5", 3);
        applyPointsButton = new JButton("Appliquer Points");
        styleSmallButton(applyPointsButton);
        applyPointsButton.addActionListener(e -> applyPoints());
        pointsPanel.add(startXLabel);
        pointsPanel.add(startXField);
        pointsPanel.add(startYLabel);
        pointsPanel.add(startYField);
        pointsPanel.add(new JLabel());
        pointsPanel.add(goalXLabel);
        pointsPanel.add(goalXField);
        pointsPanel.add(goalYLabel);
        pointsPanel.add(goalYField);
        pointsPanel.add(applyPointsButton);

        // Panel pour obstacles
        JPanel obstaclesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        obstaclesPanel.setBackground(parametersPanel.getBackground());
        randomObstaclesButton = new JRadioButton("Obstacles Aléatoires", false);
        manualObstaclesButton = new JRadioButton("Obstacles Manuels", true);
        ButtonGroup obstacleGroup = new ButtonGroup();
        obstacleGroup.add(randomObstaclesButton);
        obstacleGroup.add(manualObstaclesButton);
        JLabel obstacleLabel = new JLabel("Coordonnées (x,y;x,y;...) :");
        obstacleCoordsField = new JTextField("", 10);
        applyObstaclesButton = new JButton("Appliquer Obstacles");
        styleSmallButton(applyObstaclesButton);
        applyObstaclesButton.addActionListener(e -> applyObstacles());
        obstaclesPanel.add(randomObstaclesButton);
        obstaclesPanel.add(manualObstaclesButton);
        obstaclesPanel.add(obstacleLabel);
        obstaclesPanel.add(obstacleCoordsField);
        obstaclesPanel.add(applyObstaclesButton);

        // Panel pour types de terrain
        JPanel terrainPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        terrainPanel.setBackground(parametersPanel.getBackground());
        JLabel terrainLabel = new JLabel("Type de terrain :");
        terrainTypeCombo = new JComboBox<>(TerrainType.values());
        JLabel terrainCoordsLabel = new JLabel("Coordonnées (x,y;x,y;...) :");
        terrainCoordsField = new JTextField("", 10);
        applyTerrainButton = new JButton("Appliquer Terrain");
        styleSmallButton(applyTerrainButton);
        applyTerrainButton.addActionListener(e -> applyTerrain());
        terrainPanel.add(terrainLabel);
        terrainPanel.add(terrainTypeCombo);
        terrainPanel.add(terrainCoordsLabel);
        terrainPanel.add(terrainCoordsField);
        terrainPanel.add(applyTerrainButton);

        // Label pour coût total
        coutLabel = new JLabel("Coût total : 0.0");
        coutLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        // Ajout des panels
        parametersPanel.add(pointsPanel);
        parametersPanel.add(Box.createVerticalStrut(10));
        parametersPanel.add(obstaclesPanel);
        parametersPanel.add(Box.createVerticalStrut(10));
        parametersPanel.add(terrainPanel);
        parametersPanel.add(Box.createVerticalStrut(10));
        parametersPanel.add(coutLabel);
        parametersPanel.add(Box.createVerticalGlue());

        mainPanel.add(parametersPanel, BorderLayout.WEST);

        // Panel pour les logs
        logArea = new JTextArea(5, 50);
        logArea.setEditable(false);
        logArea.setBackground(new Color(245, 245, 245));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        logArea.setFont(new Font("Arial", Font.PLAIN, 12));
        scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("LOG"));
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        // Initialisation de la grille
        grille = new GrilleQLearning(GRID_SIZE); // GRID_SIZE = 6
        Cellule positionInitiale = grille.getCellule(0, 0);
        personnage = new Personnage("Personnage 1", positionInitiale, grille, "images/personnage.png");
        objectif = new Coordonnee(GRID_SIZE - 1, GRID_SIZE - 1);
        grillePanel = new GrillePanel(grille);
        grillePanel.setPreferredSize(new Dimension(GRID_SIZE * CELL_SIZE, GRID_SIZE * CELL_SIZE));
        initGrille();
        mainPanel.add(grillePanel, BorderLayout.CENTER);

        // Panel des boutons
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lancerButton = new JButton("Lancer QLearning");
        styleButton(lancerButton, new Color(144, 238, 144));
        lancerButton.addActionListener(e -> {
            log("LANCER cliqué");
            lancerQLearning();
        });

        JButton retourButton = new JButton("RETOUR");
        styleButton(retourButton, new Color(240, 128, 128));
        retourButton.addActionListener(e -> {
            log("RETOUR cliqué, fermeture de la fenêtre");
            stopThreadIfRunning();
            dispose();
        });

        buttonPanel.add(lancerButton);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(retourButton);
        buttonPanel.add(Box.createVerticalGlue());

        mainPanel.add(buttonPanel, BorderLayout.EAST);

        add(mainPanel);
        pack();
    }
    // Méthode pour appliquer les points de départ et d'arrivée
    private void applyPoints() {
        try {
            int startX = Integer.parseInt(startXField.getText().trim());
            int startY = Integer.parseInt(startYField.getText().trim());
            int goalX = Integer.parseInt(goalXField.getText().trim());
            int goalY = Integer.parseInt(goalYField.getText().trim());

            // Vérifications des coordonnées
            if (!grille.isValid(startX, startY) || !grille.isValid(goalX, goalY)) {
                throw new IllegalArgumentException("Coordonnées hors limites (0 à " + (grille.getTaille() - 1) + ")");
            }
            if (grille.estObstacle(startX, startY)) {
                throw new IllegalArgumentException("Position de départ est un obstacle");
            }
            if (grille.estObstacle(goalX, goalY)) {
                throw new IllegalArgumentException("Position d’arrivée est un obstacle");
            }
            if (startX == goalX && startY == goalY) {
                throw new IllegalArgumentException("Départ et arrivée ne peuvent pas être identiques");
            }

            personnage.setPosition(new Coordonnee(startX, startY));
            objectif = new Coordonnee(goalX, goalY);
            log("Points appliqués - Départ : (" + startX + "," + startY + "), Arrivée : (" + goalX + "," + goalY + ")");
            initGrille();
        } catch (Exception e) {
            log("Erreur : " + e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void applyObstacles() {
        try {
            grille = new GrilleQLearning(GRID_SIZE); 
            int startX = Integer.parseInt(startXField.getText().trim());
            int startY = Integer.parseInt(startYField.getText().trim());
            int goalX = Integer.parseInt(goalXField.getText().trim());
            int goalY = Integer.parseInt(goalYField.getText().trim());


            Cellule nouvellePositionInitiale = grille.getCellule(startX, startY);
            personnage = new Personnage("Personnage 1", nouvellePositionInitiale, grille, "images/personnage.png");
            objectif = new Coordonnee(goalX, goalY);

            // Appliquer les obstacles
            if (randomObstaclesButton.isSelected()) {
                int numObstacles = GRID_SIZE;
                ObstacleManager.placerObstaclesAleatoires(grille, numObstacles);
                log("Obstacles aléatoires placés : " + numObstacles);
            } else {
                String input = obstacleCoordsField.getText().trim();
                if (!input.isEmpty()) {
                    ObstacleManager.placerObstaclesManuels(grille, input);
                    log("Obstacles manuels appliqués : " + input);
                } else {
                    log("Aucun obstacle manuel spécifié");
                }
            }

            // Vérification de la validité du chemin
            QLearning tempQLearning = new QLearning(grille, personnage, objectif, 0.1, 0.9, 0.8, 1000, logger);
            if (!tempQLearning.isPathPossible(grille, new Coordonnee(startX, startY), new Coordonnee(goalX, goalY))) {
                throw new IllegalArgumentException("Aucun chemin possible avec ces obstacles");
            }

            // Terrain et grille visuelle
            TerrainManager.assignerTerrainsAleatoires(grille, 50, 30, 15, 5);
            initGrille(); 
        } catch (Exception e) {
            log("Erreur : " + e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void applyTerrain() {
        try {
            String input = terrainCoordsField.getText().trim();
            TerrainType terrain = (TerrainType) terrainTypeCombo.getSelectedItem();
            if (!input.isEmpty()) {
                TerrainManager.assignerTerrainManuel(grille, input, terrain);
                log("Terrain " + terrain + " appliqué aux coordonnées : " + input);
            } else {
                log("Aucune coordonnée de terrain spécifiée");
            }
            initGrille();
        } catch (Exception e) {
            log("Erreur : " + e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initGrille() {
        grillePanel.removeAll();

        ArrayList<Cellule> cheminOptimal = (qLearning != null) ? qLearning.getCheminOptimal() : new ArrayList<>();


        GridLayout gridLayout = new GridLayout(grille.getTaille(), grille.getTaille());
        grillePanel.setLayout(gridLayout); 

        // Parcours de la grille et ajout des cellules
        for (int i = 0; i < grille.getTaille(); i++) {
            for (int j = 0; j < grille.getTaille(); j++) {
                JPanel cell = new JPanel();
                cell.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));

                final int finalI = i;
                final int finalJ = j;

                Cellule cellule = grille.getCellule(i, j);
                if (cellule == null || !(cellule instanceof CelluleTerrain)) {
                    continue;
                }

                CelluleTerrain celluleTerrain = (CelluleTerrain) cellule;


                if (celluleTerrain.isObstacle()) {
                    cell.setBackground(TerrainType.WALL.getColor());
                } else if (finalI == personnage.getX() && finalJ == personnage.getY()) {
                    cell.setBackground(Color.RED);
                } else if (finalI == objectif.getX() && finalJ == objectif.getY()) {
                    cell.setBackground(Color.GREEN);
                } else {
                    cell.setBackground(celluleTerrain.getTerrain().getColor());  
                }

                JLabel costLabel = new JLabel(String.format("%.2f", celluleTerrain.getTerrain().getReward()));
                costLabel.setForeground(Color.WHITE);
                costLabel.setFont(new Font("Arial", Font.PLAIN, 10));
                cell.add(costLabel);

                cell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                grillePanel.add(cell); 
            }
        }


        grillePanel.revalidate();
        grillePanel.repaint();
    }



    private void lancerQLearning() {
        try {
            stopThreadIfRunning();
            logArea.setText("");
            qLearning = new QLearning(grille, personnage, objectif, 0.1, 0.9, 0.8, 1000, logger);
            
            SwingUtilities.invokeLater(() -> {
                animationThread = new Thread(QLearningGUI.this);
                animationThread.start();
            });
        } catch (Exception e) {
            log("Erreur : " + e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }


    @Override
    public void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }


    private void styleButton(JButton button, Color color) {
        button.setMaximumSize(new Dimension(120, 35));
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.PLAIN, 12));
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
    }

    private void styleSmallButton(JButton button) {
        button.setMaximumSize(new Dimension(100, 30));
        button.setBackground(new Color(200, 200, 200));
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.PLAIN, 10));
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
    }

    private void updateCoutLabel() {
        coutLabel.setText("Coût total : " + String.format("%.2f", totalCost));
    }

    private void stopThreadIfRunning() {
        if (!stop) {
            stop = true;
            if (animationThread != null && animationThread.isAlive()) {
                try {
                    animationThread.interrupt();
                    animationThread.join(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            log("Animation stoppée.");
        }
    }

    @Override
    public void run() {
        stop = false;
        log("Démarrage de l'animation...");

        try {
            totalCost = 0;
            initGrille();
            updateCoutLabel();

            qLearning.apprendre();
            log("Apprentissage Q-Learning terminé");
            qLearning.genererCheminOptimal();
            ArrayList<Cellule> cheminOptimal = qLearning.getCheminOptimal();

            if (cheminOptimal.isEmpty()) {
                log("Erreur : Chemin optimal vide");
                JOptionPane.showMessageDialog(this, "Aucun chemin possible.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (Cellule cellule : cheminOptimal) {
                if (stop) {
                    log("Animation interrompue");
                    break;
                }
                personnage.setPosition(cellule.getCoordonnee());
                totalCost += ((CelluleTerrain) cellule).getTerrain().getReward();
                SwingUtilities.invokeLater(() -> {
                    initGrille();
                    updateCoutLabel();
                    log("Position : " + cellule.getCoordonnee() + ", Récompense : " + ((CelluleTerrain) cellule).getTerrain().getReward());
                });
                Thread.sleep(500); 
            }

            SwingUtilities.invokeLater(() -> {
                log("Animation terminée. Récompense totale : " + totalCost);
                if (personnage.getPosition().getCoordonnee().equals(objectif)) {
                    JOptionPane.showMessageDialog(this, "Objectif atteint ! Récompense totale : " + totalCost);
                } else {
                    JOptionPane.showMessageDialog(this, "Objectif non atteint.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            });
        } catch (Exception e) {
            log("Erreur : " + e.getMessage());
        } finally {
            stop = true;
        }
    }

    public void display() {
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            QLearningGUI gui = new QLearningGUI();
            gui.display();
        });
    }
}