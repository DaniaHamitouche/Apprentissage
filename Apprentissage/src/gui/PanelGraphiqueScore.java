package gui;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import org.jfree.chart.axis.CategoryLabelPositions;

public class PanelGraphiqueScore extends JPanel {

	private static final long serialVersionUID = 1L;

	public PanelGraphiqueScore(ArrayList<String> scores) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        int joueurWins = 0;
        int iaWins = 0;
        for (String gagnant : scores) {
            if ("Joueur".equals(gagnant)) joueurWins++;
            else if ("IA".equals(gagnant)) iaWins++;
        }

        dataset.addValue(joueurWins, "Joueur", "Victoires");
        dataset.addValue(iaWins, "IA", "Victoires");

        JFreeChart barChart = ChartFactory.createBarChart(
                "Score total", 
                "Participant", 
                "Nombre de victoires", 
                dataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL, 
                true, // Afficher la légende
                true, // Afficher les tooltips
                false // Afficher les URLs
        );

        // Personnalisation du graphique
        CategoryPlot plot = barChart.getCategoryPlot();

        // Personnalisation de l'axe X
        CategoryAxis categoryAxis = plot.getDomainAxis();
        categoryAxis.setLabel("Participant"); 
        categoryAxis.setCategoryLabelPositions(CategoryLabelPositions.STANDARD);

        // Personnalisation de l'axe Y
        NumberAxis numberAxis = (NumberAxis) plot.getRangeAxis();
        numberAxis.setLabel("Nombre de victoires"); 
        numberAxis.setAutoRangeIncludesZero(true);

        // Ajout du panel avec le graphique
        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(new Dimension(800, 600)); 
        chartPanel.setMouseWheelEnabled(true);
        this.setLayout(new BorderLayout());
        this.add(chartPanel, BorderLayout.CENTER);
    }
}
