package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MinMaxChartPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private ArrayList<String> scores;
    private ArrayList<Long> tempsIA;

    public MinMaxChartPanel(ArrayList<String> scores, ArrayList<Long> tempsIA) {
        this.scores = scores;
        this.tempsIA = tempsIA;

        setLayout(new BorderLayout());

        // Créer un panel pour contenir les boutons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton partiesGagneesButton = new JButton("Voir Graphique des Parties Gagnées");
        JButton evolutionIAButton = new JButton("Voir Graphique de l'Évolution IA");

        buttonPanel.add(partiesGagneesButton);
        buttonPanel.add(evolutionIAButton);

        add(buttonPanel, BorderLayout.NORTH);


        partiesGagneesButton.addActionListener(e -> {
            // Créer un JTabbedPane pour gérer les onglets
            JTabbedPane tabbedPane = new JTabbedPane();

            // Ajouter le graphique des victoires
            PanelGraphiqueScore scorePanel = new PanelGraphiqueScore(scores);
            tabbedPane.addTab("Graphique des Victoires", scorePanel);

            // Ajouter le graphique de l'évolution de l'IA
            PanelGraphiqueTempsIA tempsPanel = new PanelGraphiqueTempsIA(tempsIA);
            tabbedPane.addTab("Graphique de l'Évolution IA", tempsPanel);

            // Créer un JFrame pour contenir le JTabbedPane
            JFrame frame = new JFrame("Graphiques");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(tabbedPane);  
            frame.setVisible(true);  
        });

        evolutionIAButton.addActionListener(e -> {
        });
    }
}
