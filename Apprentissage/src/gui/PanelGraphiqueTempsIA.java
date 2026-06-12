package gui;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.util.ArrayList;

public class PanelGraphiqueTempsIA extends JFrame {

	private static final long serialVersionUID = 1L;
	private ArrayList<Long> tempsReflexionIA;

    public PanelGraphiqueTempsIA(ArrayList<Long> tempsReflexionIA) {
        this.tempsReflexionIA = tempsReflexionIA;
        initUI();
    }

    private void initUI() {
        setTitle("Évolution des Temps de Réflexion de l'IA");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Créer une série de données pour le graphique
        XYSeries series = new XYSeries("Temps de réflexion de l'IA");
        for (int i = 0; i < tempsReflexionIA.size(); i++) {
            series.add(i + 1, tempsReflexionIA.get(i)); 
        }

        // Créer une collection de séries
        XYSeriesCollection dataset = new XYSeriesCollection(series);

        // Créer le graphique
        JFreeChart chart = ChartFactory.createXYLineChart(
                "Évolution des Temps de Réflexion de l'IA",
                "Tour", // Titre de l'axe X
                "Temps (ms)", // Titre de l'axe Y
                dataset, // Données
                PlotOrientation.VERTICAL, // Orientation du graphique
                true, // Légende
                true, // Tooltips
                false // URLs
        );

        // Personnalisation des axes
        XYPlot plot = (XYPlot) chart.getPlot();
        plot.setDomainPannable(true);
        plot.setRangePannable(true);

        // Configuration des axes
        NumberAxis domainAxis = new NumberAxis("Tour");
        domainAxis.setAutoRange(true); 
        plot.setDomainAxis(domainAxis);

        NumberAxis rangeAxis = new NumberAxis("Temps (ms)");
        rangeAxis.setAutoRangeIncludesZero(true); 
        plot.setRangeAxis(rangeAxis);

        // Affichage du graphique dans un panel
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
        chartPanel.setMouseWheelEnabled(true);
        setContentPane(chartPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ArrayList<Long> tempsReflexionIA = new ArrayList<>();
            tempsReflexionIA.add(50L);
            tempsReflexionIA.add(120L);
            tempsReflexionIA.add(80L);
            tempsReflexionIA.add(150L);
            tempsReflexionIA.add(110L);
            
            PanelGraphiqueTempsIA panel = new PanelGraphiqueTempsIA(tempsReflexionIA);
            panel.setVisible(true);
        });
    }
}
