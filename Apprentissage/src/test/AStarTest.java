package test;

import data.Grille;
import data.Cellule;
import data.Coordonnee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;

public class AstarTest {

    private Grille grille;
    private Cellule depart;
    private Cellule arrivee;
    private Astar astar;

    @BeforeEach
    public void setUp() {
        // Création d'une grille fictive pour les tests
        grille = new Grille(5, 5);  // Exemple : une grille 5x5

        // Position de départ et d'arrivée
        depart = grille.getCellule(0, 0);  // Coin supérieur gauche
        arrivee = grille.getCellule(4, 4);  // Coin inférieur droit

        // Création de l'algorithme A*
        astar = new Astar(grille, depart, arrivee);
    }

    @Test
    public void testCalculerChemin() {
        // Test du calcul du chemin
        ArrayList<Cellule> chemin = astar.calculerChemin();

        // Vérification que le chemin n'est pas nul
        assertNotNull(chemin, "Le chemin trouvé ne doit pas être nul");

        // Vérification que le dernier élément du chemin est bien l'arrivée
        assertEquals(arrivee, chemin.get(chemin.size() - 1), "Le dernier élément du chemin doit être l'arrivée");
    }

    @Test
    public void testCasSansChemin() {
        // Créer un obstacle qui bloque le chemin
        Cellule obstacle = grille.getCellule(2, 2);  // Par exemple, un obstacle au centre
        grille.setObstacle(obstacle);

        // Calcul du chemin
        ArrayList<Cellule> chemin = astar.calculerChemin();

        // Vérification qu'aucun chemin n'a été trouvé (chemin doit être nul)
        assertNull(chemin, "Aucun chemin ne doit être trouvé si un obstacle bloque le chemin");
    }

    @Test
    public void testCasesExplorees() {
        // Vérification du nombre de cellules explorées
        astar.calculerChemin();
        int casesExplorees = astar.getCasesExplorees();
        
        // Vérification que le nombre de cellules explorées est supérieur à 0
        assertTrue(casesExplorees > 0, "Il doit y avoir des cellules explorées");
    }

    @Test
    public void testCoutTotal() {
        // Test du calcul du coût total du chemin
        ArrayList<Cellule> chemin = astar.calculerChemin();
        int coutTotal = astar.getCoutTotal();
        
        // Vérification que le coût total est cohérent (le coût est calculé à partir des cellules parcourues)
        assertTrue(coutTotal >= 0, "Le coût total doit être supérieur ou égal à 0");
    }

    @Test
    public void testHeuristic() {
        // Test de la fonction heuristique (distance de Manhattan)
        Coordonnee coordA = new Coordonnee(0, 0);
        Coordonnee coordB = new Coordonnee(3, 4);

        int heuristic = astar.heuristic(coordA, coordB);
        
        // La distance de Manhattan entre (0,0) et (3,4) est 7
        assertEquals(7, heuristic, "La distance heuristique (Manhattan) doit être correcte");
    }

    @Test
    public void testSettersAndGetters() {
        // Test des setters et getters
        astar.setDepart(grille.getCellule(1, 1));
        astar.setArrivee(grille.getCellule(3, 3));

        assertEquals(grille.getCellule(1, 1), astar.getDepart(), "Le départ doit être correctement mis à jour");
        assertEquals(grille.getCellule(3, 3), astar.getArrivee(), "L'arrivée doit être correctement mise à jour");
    }
}
