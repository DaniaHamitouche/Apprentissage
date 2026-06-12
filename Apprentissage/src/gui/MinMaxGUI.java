package gui;

import data.Coup;
import data.EtatJeu;

import javax.swing.*;

import core.GestionMinMax;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MinMaxGUI extends JFrame implements Runnable {

    private static final long serialVersionUID = 1L;
    private PiecePanel piecePanel;
    private JTextField speedField;
    private JTextField piecesField;
    private JLabel piecesLeftLabel;
    private JLabel turnLabel;
    private JTextArea logArea;
    private float currentSpeed = 1.0f;
    private int piecesRestantes = 13;
    private int piecesInitiales = 13;
    private int profondeurMinMax = 1;
    private int profondeurMax;
    private boolean tourJoueur = true;
    private boolean stop = true;
    private Thread animationThread;
    private JRadioButton easyButton;
    private JRadioButton hardButton;
    private ArrayList<JButton> retirerButtons;
    private JButton partiesGagneesButton;
    private JButton evolutionIAButton;
    private ArrayList<Long> tempsReflexionIA = new ArrayList<>();



    public MinMaxGUI() {
        super("MinMax - Jeu des Pièces");
        retirerButtons = new ArrayList<>(); 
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
        setSize(800, 600);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("MinMax - Retirer des Pièces", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(25, 25, 112));
        title.setBackground(new Color(173, 216, 230));
        title.setOpaque(true);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel parametersPanel = new JPanel();
        parametersPanel.setLayout(new BoxLayout(parametersPanel, BoxLayout.Y_AXIS));
        parametersPanel.setBackground(new Color(240, 248, 255));
        parametersPanel.setBorder(BorderFactory.createTitledBorder("PARAMETRES"));

        JPanel piecesLine = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        piecesLine.setBackground(parametersPanel.getBackground());
        JLabel piecesLabel = new JLabel("Pièces :");
        piecesField = new JTextField(Integer.toString(piecesInitiales), 5);
        JButton applyPiecesButton = new JButton("Appliquer");
        applyPiecesButton.addActionListener(e -> applyNewPieces());
        piecesLine.add(piecesLabel);
        piecesLine.add(piecesField);
        piecesLine.add(applyPiecesButton);

        JPanel speedLine = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        speedLine.setBackground(parametersPanel.getBackground());
        JLabel speedLab = new JLabel("Vitesse :");
        speedField = new JTextField("1.0", 5);
        JButton applySpeedButton = new JButton("Appliquer");
        applySpeedButton.addActionListener(e -> applyNewSpeed());
        speedLine.add(speedLab);
        speedLine.add(speedField);
        speedLine.add(applySpeedButton);

        JPanel piecesLeftLine = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        piecesLeftLine.setBackground(parametersPanel.getBackground());
        JLabel piecesLeftLab = new JLabel("Pièces restantes :");
        piecesLeftLabel = new JLabel(String.valueOf(piecesRestantes));
        piecesLeftLine.add(piecesLeftLab);
        piecesLeftLine.add(piecesLeftLabel);

        JPanel turnLine = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        turnLine.setBackground(parametersPanel.getBackground());
        JLabel turnLab = new JLabel("Tour :");
        turnLabel = new JLabel("Joueur");
        turnLine.add(turnLab);
        turnLine.add(turnLabel);

        easyButton = new JRadioButton("Facile", true);
        hardButton = new JRadioButton("Difficile");
        ButtonGroup difficultyGroup = new ButtonGroup();
        difficultyGroup.add(easyButton);
        difficultyGroup.add(hardButton);

        parametersPanel.add(Box.createVerticalStrut(10));
        parametersPanel.add(piecesLine);
        parametersPanel.add(speedLine);
        parametersPanel.add(Box.createVerticalStrut(20));
        parametersPanel.add(piecesLeftLine);
        parametersPanel.add(turnLine);
        parametersPanel.add(Box.createVerticalStrut(20));
        parametersPanel.add(easyButton);
        parametersPanel.add(hardButton);
        parametersPanel.add(Box.createVerticalGlue());

        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        statsPanel.setBackground(parametersPanel.getBackground());

        partiesGagneesButton = new JButton("Voir Parties Gagnées");
        evolutionIAButton = new JButton("Voir Évolution IA");

        statsPanel.add(partiesGagneesButton);
        statsPanel.add(evolutionIAButton);

        parametersPanel.add(Box.createVerticalStrut(10));
        parametersPanel.add(statsPanel);

        mainPanel.add(parametersPanel, BorderLayout.WEST);

        piecePanel = new PiecePanel(piecesRestantes);
        piecePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        evolutionIAButton.addActionListener(e -> afficherEvolutionIA());
        partiesGagneesButton.addActionListener(e -> afficherGraphiqueScore());

        mainPanel.add(piecePanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton startButton = new JButton("LANCER");
        styleButton(startButton, new Color(144, 238, 144));
        startButton.addActionListener(new StartAction());

        JButton retirer1Btn = new JButton("RETIRER 1");
        styleButton(retirer1Btn, new Color(173, 216, 230));
        retirer1Btn.addActionListener(e -> joueurRetire(1));
        retirerButtons.add(retirer1Btn); 

        JButton retirer2Btn = new JButton("RETIRER 2");
        styleButton(retirer2Btn, new Color(173, 216, 230));
        retirer2Btn.addActionListener(e -> joueurRetire(2));
        retirerButtons.add(retirer2Btn); 

        JButton retirer3Btn = new JButton("RETIRER 3");
        styleButton(retirer3Btn, new Color(173, 216, 230));
        retirer3Btn.addActionListener(e -> joueurRetire(3));
        retirerButtons.add(retirer3Btn); 

        JButton stopButton = new JButton("STOP");
        styleButton(stopButton, new Color(255, 215, 0));
        stopButton.addActionListener(e -> stopThreadIfRunning());

        JButton backButton = new JButton("RETOUR");
        styleButton(backButton, new Color(240, 128, 128));
        backButton.addActionListener(e -> dispose());

        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(startButton);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(retirer1Btn);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(retirer2Btn);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(retirer3Btn);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(stopButton);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(backButton);
        buttonPanel.add(Box.createVerticalGlue());

        mainPanel.add(buttonPanel, BorderLayout.EAST);

        logArea = new JTextArea(5, 50);
        logArea.setEditable(false);
        logArea.setBackground(new Color(245, 245, 245));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("DEROULEMENT"));
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);
        setBoutonsJoueurActifs(false);
    }

    public void display() {
        setVisible(true);
    }

    @Override
    public void run() {
        log("Tour de l'IA commencé (vitesse=" + currentSpeed + " action/s).");
        while (!stop && !tourJoueur && piecesRestantes > 0) {
            try {
                long delay = (long) (1000 / currentSpeed);
                if (delay < 1) delay = 1;
                Thread.sleep(delay);
            } catch (InterruptedException ignored) {
            }

            if (!stop) {
                int coupIA = determinerCoupIA();
                piecesRestantes -= coupIA;
                tourJoueur = true;

                SwingUtilities.invokeLater(() -> {
                    log("IA retire " + coupIA + " pièce(s).");
                    majEtatAffichage();
                    if (verifierFin()) {
                        stop = true;
                    } else {
                        log("À vous de jouer !");
                        setBoutonsJoueurActifs(true);
                    }
                });
            }
        }
        log("Tour de l'IA fini.");
    }

    private void startAnimation() {
        stopThreadIfRunning();
        piecesRestantes = piecesInitiales;
        profondeurMax = piecesInitiales;
        tourJoueur = true;
        majEtatAffichage();
        setBoutonsJoueurActifs(true);
        log("Partie démarrée avec " + piecesInitiales + " pièces.");
    }

    private void stopThreadIfRunning() {
        if (!stop) {
            stop = true;
            if (animationThread != null && animationThread.isAlive()) {
                animationThread.interrupt();
            }
            log("Animation stoppée.");
        }
    }

    private class StartAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            log("LANCER cliqué");
            startAnimation();
        }
    }

    private void joueurRetire(int nb) {
        if (piecesRestantes <= 0 || !tourJoueur) return;

        piecesRestantes -= nb;
        log("Vous retirez " + nb + " pièce(s).");
        tourJoueur = false;
        majEtatAffichage();

        if (!verifierFin()) {
            setBoutonsJoueurActifs(false);
            stop = false;
            animationThread = new Thread(this);
            animationThread.start();
        }
    }

    private int determinerCoupIA() {
        long startTime = System.currentTimeMillis();

        EtatJeu etat = new EtatJeu(piecesRestantes, false);
        profondeurMinMax = easyButton.isSelected() ? 1 : profondeurMax;
        GestionMinMax gestion = new GestionMinMax(profondeurMinMax);
        Coup coup = gestion.trouverMeilleurCoup(etat);

        long endTime = System.currentTimeMillis(); 
        long timeTaken = endTime - startTime; 

        tempsReflexionIA.add(timeTaken);

        return coup.getPiecesRetirees();
    }
    
    private void afficherEvolutionIA() {
        if (tempsReflexionIA.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucune donnée à afficher.");
        } else {
            PanelGraphiqueTempsIA fenetre = new PanelGraphiqueTempsIA(tempsReflexionIA);
            fenetre.setVisible(true);
        }
    }
    private void afficherGraphiqueScore() {
        JFrame frame = new JFrame("Graphique des Victoires");
        frame.setSize(800, 600); 
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ArrayList<String> scores = new ArrayList<>();
        scores.add("Joueur");
        scores.add("IA");
        scores.add("Joueur");
        scores.add("IA");
        scores.add("Joueur");


        PanelGraphiqueScore scorePanel = new PanelGraphiqueScore(scores);


        frame.add(scorePanel);
        frame.setVisible(true); 
    }



    private void setBoutonsJoueurActifs(boolean actif) {
        for (JButton button : retirerButtons) {
            int nb = Integer.parseInt(button.getText().split(" ")[1]);
            button.setEnabled(actif && piecesRestantes >= nb);
        }
    }

    private boolean verifierFin() {
        if (piecesRestantes <= 0) {
            if (tourJoueur) {
                log("L'IA a perdu ! Vous gagnez !");
                JOptionPane.showMessageDialog(this, "L'IA a pris la dernière pièce. Vous gagnez !");
            } else {
                log("Vous avez perdu ! L'IA gagne !");
                JOptionPane.showMessageDialog(this, "Vous avez pris la dernière pièce. L'IA gagne !");
            }
            setBoutonsJoueurActifs(false);
            return true;
        }
        return false;
    }

    private void majEtatAffichage() {
        piecePanel.setNbPieces(piecesRestantes);
        piecesLeftLabel.setText(String.valueOf(piecesRestantes));
        turnLabel.setText(tourJoueur ? "Joueur" : "IA");
    }

    private void applyNewPieces() {
        try {
            int newPieces = Integer.parseInt(piecesField.getText());
            if (newPieces < 4) throw new NumberFormatException("Pièces < 4");
            stopThreadIfRunning();
            piecesInitiales = newPieces;
            piecesRestantes = newPieces;
            majEtatAffichage();
            log("Nouveau nombre de pièces : " + newPieces);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Entrez un nombre >= 4.", "Erreur", JOptionPane.ERROR_MESSAGE);
            log("ERREUR : Nombre de pièces invalide");
        }
    }

    private void applyNewSpeed() {
        try {
            float speedVal = Float.parseFloat(speedField.getText());
            if (speedVal <= 0) throw new NumberFormatException("Vitesse <= 0");
            currentSpeed = speedVal;
            log("Nouvelle vitesse : " + currentSpeed + " action/s");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Entrez un réel > 0.", "Erreur", JOptionPane.ERROR_MESSAGE);
            log("ERREUR : Vitesse invalide");
        }
    }

    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void styleButton(JButton button, Color color) {
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(150, 40));
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MinMaxGUI gui = new MinMaxGUI();
            gui.display();
        });
    }
}