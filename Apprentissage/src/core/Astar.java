package core;

import data.Grille;
import data.Cellule;
import data.Coordonnee;
import java.util.*;

/**
 * Algorithme AStar
 */
public class Astar {
    private Grille grille; 
    private Cellule depart; 
    private Cellule arrivee; 

    private HashMap<Cellule, Cellule> cameFrom; 
    private HashMap<Cellule, Integer> gScore; 
    private HashMap<Cellule, Integer> fScore; 
    
    private ArrayList<Cellule> openList; 
    private int casesExplorees = 0; 
    private int coutTotal = 0; 

    /**
     * Constructeur de l'algorithme A*.
     */
    public Astar(Grille grille, Cellule depart, Cellule arrivee) {
        this.grille = grille;
        this.depart = depart;
        this.arrivee = arrivee;
        this.cameFrom = new HashMap<>();
        this.gScore = new HashMap<>();
        this.fScore = new HashMap<>();
        this.openList = new ArrayList<>();

        // Initialisation des coûts pour la cellule de départ
        gScore.put(depart, 0);
        fScore.put(depart, heuristic(depart.getCoordonnee(), arrivee.getCoordonnee()));
        openList.add(depart);
    }

    /**
     * Calcule le chemin optimal de départ à l'arrivée.
     *
     * elle retourne Liste des cellules représentant le chemin ou null si aucun chemin trouvé.
     */
    public ArrayList<Cellule> calculerChemin() {
        while (!openList.isEmpty()) { 
            Cellule current = openList.remove(0);
            casesExplorees++;

            if (current.equals(arrivee)) {
                return reconstruireChemin(current);
            }

            //  Exploration des voisins
            for (Cellule voisin : grille.getVoisins(current)) {
                int tentativeGScore = gScore.getOrDefault(current, Integer.MAX_VALUE) + 1;


                if (tentativeGScore < gScore.getOrDefault(voisin, Integer.MAX_VALUE)) {
                    cameFrom.put(voisin, current); 
                    gScore.put(voisin, tentativeGScore);
                    fScore.put(voisin, tentativeGScore + heuristic(voisin.getCoordonnee(), arrivee.getCoordonnee()));

                    if (!openList.contains(voisin)) {
                        openList.add(voisin);
                    }
                }
            }
            Collections.sort(openList, Comparator.comparingInt(c -> fScore.getOrDefault(c, Integer.MAX_VALUE)));
        }
        return null; 
    }

    /**
     * Retourne le nombre de cellules explorées.
     */
    public int getCasesExplorees() {
        return casesExplorees;
    }

    /**
     * Retourne le coût total du chemin trouvé.
     */
    public int getCoutTotal() {
        return coutTotal;
    }

    /**
     * Reconstruit le chemin optimal en remontant les prédécesseurs.
     */
    private ArrayList<Cellule> reconstruireChemin(Cellule current) {
        ArrayList<Cellule> chemin = new ArrayList<>();
        while (cameFrom.containsKey(current)) { 
            chemin.add(current);
            current = cameFrom.get(current); 
            coutTotal++;
        }
        Collections.reverse(chemin); 
        return chemin;
    }

    /**
     * Fonction heuristique : distance de Manhattan entre deux coordonnées.
     *
     *  a Première coordonnée.
     *  b Seconde coordonnée.
     *  Distance heuristique entre les deux coordonnées.
     */
    private int heuristic(Coordonnee a, Coordonnee b) {
        return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
    }

	public Grille getGrille() {
		return grille;
	}

	public void setGrille(Grille grille) {
		this.grille = grille;
	}

	public Cellule getDepart() {
		return depart;
	}

	public void setDepart(Cellule depart) {
		this.depart = depart;
	}

	public Cellule getArrivee() {
		return arrivee;
	}

	public void setArrivee(Cellule arrivee) {
		this.arrivee = arrivee;
	}

	public HashMap<Cellule, Cellule> getCameFrom() {
		return cameFrom;
	}

	public void setCameFrom(HashMap<Cellule, Cellule> cameFrom) {
		this.cameFrom = cameFrom;
	}

	public HashMap<Cellule, Integer> getgScore() {
		return gScore;
	}

	public void setgScore(HashMap<Cellule, Integer> gScore) {
		this.gScore = gScore;
	}

	public HashMap<Cellule, Integer> getfScore() {
		return fScore;
	}

	public void setfScore(HashMap<Cellule, Integer> fScore) {
		this.fScore = fScore;
	}

	public void setCasesExplorees(int casesExplorees) {
		this.casesExplorees = casesExplorees;
	}

	public void setCoutTotal(int coutTotal) {
		this.coutTotal = coutTotal;
	}
    
}
