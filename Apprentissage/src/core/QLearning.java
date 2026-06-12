package core;

import data.Cellule;
import data.Coordonnee;
import data.Grille;
import data.Personnage;

import java.util.*;

public class QLearning {
    private final Grille grille;
    private final Personnage personnage;
    private final Coordonnee objectif;
    private final Coordonnee positionInitiale;
    private final double[][] qTable;
    private final Random random;
    private final double alpha;
    private final double gamma;
    private final double epsilonInitial;
    private final double epsilonMin = 0.05;
    private final double epsilonDecay = 0.999;
    private final int maxEpisodes;
    private final int iterationsMax;
    private final Logger logger;
    
    private ArrayList<Cellule> cheminOptimal;
    private Set<List<Coordonnee>> cheminsExplores;
    private int iterations;
    private double coutTotal;

    public QLearning(Grille grille, Personnage personnage, Coordonnee objectif,
                     double alpha, double gamma, double epsilonInitial, int profondeurQ, Logger logger) {
        this.grille = Objects.requireNonNull(grille);
        this.personnage = Objects.requireNonNull(personnage);
        this.objectif = Objects.requireNonNull(objectif);
        this.positionInitiale = new Coordonnee(personnage.getX(), personnage.getY());
        this.logger = logger;
        this.alpha = validateAlpha(alpha);
        this.gamma = validateGamma(gamma);
        this.epsilonInitial = validateEpsilon(epsilonInitial);
        this.iterationsMax = profondeurQ * 1000;
        this.maxEpisodes = 20000;
        
        int taille = grille.getTaille();
        this.qTable = new double[taille * taille][4];
        this.random = new Random();
        this.cheminOptimal = new ArrayList<>();
        this.cheminsExplores = new HashSet<>();
        this.iterations = 0;
        this.coutTotal = 0.0;
        
        validatePositions();
    }

    private double validateAlpha(double alpha) {
        if (alpha <= 0 || alpha > 1) throw new IllegalArgumentException("Alpha invalide");
        return alpha;
    }

    private double validateGamma(double gamma) {
        if (gamma < 0 || gamma >= 1) throw new IllegalArgumentException("Gamma invalide");
        return gamma;
    }

    private double validateEpsilon(double epsilon) {
        if (epsilon < 0 || epsilon > 1) throw new IllegalArgumentException("Epsilon invalide");
        return epsilon;
    }

    private void validatePositions() {
        if (!grille.isValid(personnage.getX(), personnage.getY()) ||
            !grille.isValid(objectif.getX(), objectif.getY())) {
            throw new IllegalArgumentException("Position invalide");
        }
        if (grille.estObstacle(personnage.getX(), personnage.getY()) ||
            grille.estObstacle(objectif.getX(), objectif.getY())) {
            throw new IllegalArgumentException("Lac infranchissable");
        }
        if (personnage.getX() == objectif.getX() && personnage.getY() == objectif.getY()) {
            throw new IllegalArgumentException("La position initiale et l'objectif ne peuvent pas être identiques");
        }
        if (!isPathPossible(grille, positionInitiale, objectif)) {
            throw new IllegalArgumentException("L'objectif est inaccessible depuis la position initiale");
        }
    }

    public boolean isPathPossible(Grille grille, Coordonnee start, Coordonnee goal) {
        Queue<Coordonnee> queue = new LinkedList<>();
        Set<Coordonnee> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty()) {
            Coordonnee current = queue.poll();
            if (current.equals(goal)) {
                return true;
            }
            for (int[] dir : directions) {
                int newX = current.getX() + dir[0];
                int newY = current.getY() + dir[1];
                Coordonnee next = new Coordonnee(newX, newY);

                if (grille.isValid(newX, newY) && !grille.estObstacle(newX, newY) && !visited.contains(next)) {
                    queue.add(next);
                    visited.add(next);
                }
            }
        }
        return false;
    }

    public void apprendre() {
        iterations = 0;
        double epsilon = epsilonInitial;
        double maxQChange = Double.MAX_VALUE;
        double convergenceThreshold = 0.001;

        while (iterations < iterationsMax && maxQChange > convergenceThreshold) {
            maxQChange = 0.0;
            for (int episode = 0; episode < maxEpisodes; episode++) {
                personnage.setPosition(new Coordonnee(positionInitiale.getX(), positionInitiale.getY()));
                Cellule etat = grille.getCellule(personnage.getX(), personnage.getY());
                ArrayList<Coordonnee> cheminEpisode = new ArrayList<>();
                cheminEpisode.add(etat.getCoordonnee());

                if (logger != null) logger.log("Début de l'épisode " + episode);

                while (!etat.getCoordonnee().equals(objectif)) {
                    int indexEtat = coordToIndex(etat.getCoordonnee());
                    int action = choisirAction(indexEtat, epsilon);
                    Cellule prochainEtat = executerAction(action);

                    double recompense;
                    int indexProchain;

                    if (prochainEtat == null) {
                        recompense = -100.0;
                        indexProchain = indexEtat;
                    } else {
                        personnage.setPosition(prochainEtat.getCoordonnee());
                        recompense = calculerRecompense(prochainEtat);
                        indexProchain = coordToIndex(prochainEtat.getCoordonnee());
                        cheminEpisode.add(prochainEtat.getCoordonnee());
                        etat = prochainEtat;
                    }

                    double qValue = qTable[indexEtat][action];
                    double maxQProchain = getMaxQ(indexProchain);
                    double newQValue = qValue + alpha * (recompense + gamma * maxQProchain - qValue);
                    maxQChange = Math.max(maxQChange, Math.abs(newQValue - qValue));
                    qTable[indexEtat][action] = newQValue;

                    if (logger != null) logger.log("Mise à jour Q-table : état=" + indexEtat + ", action=" + action + ", nouvelle Q=" + qTable[indexEtat][action]);
                }
                cheminsExplores.add(new ArrayList<>(cheminEpisode));
                epsilon = Math.max(epsilonMin, epsilon * epsilonDecay);
            }
            iterations++;
            if (logger != null) logger.log("Fin de l'itération " + iterations + ", maxQChange=" + maxQChange + ", chemins explorés=" + cheminsExplores.size());
        }
    }

    private int coordToIndex(Coordonnee coord) {
        return coord.getX() * grille.getTaille() + coord.getY();
    }

    private int choisirAction(int indexEtat, double epsilon) {
        if (random.nextDouble() < epsilon) {
            List<Integer> validActions = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                Cellule next = executerAction(i);
                if (next != null) {
                    validActions.add(i);
                }
            }
            if (validActions.isEmpty()) return random.nextInt(4);
            return validActions.get(random.nextInt(validActions.size()));
        } else {
            return getMaxQAction(indexEtat);
        }
    }

    private Cellule executerAction(int action) {
        int x = personnage.getX();
        int y = personnage.getY();

        switch (action) {
            case 0: x--; break; // haut
            case 1: x++; break; // bas
            case 2: y--; break; // gauche
            case 3: y++; break; // droite
        }

        if (grille.isValid(x, y) && !grille.estObstacle(x, y)) {
            return grille.getCellule(x, y);
        }
        return null;
    }

    private double calculerRecompense(Cellule etat) {
        if (etat.getCoordonnee().equals(objectif)) return 100.0;
        if (!grille.isValid(etat.getCoordonnee().getX(), etat.getCoordonnee().getY()) ||
            grille.estObstacle(etat.getCoordonnee().getX(), etat.getCoordonnee().getY())) {
            return -100.0;
        }
        double distance = Math.abs(etat.getCoordonnee().getX() - objectif.getX()) +
                          Math.abs(etat.getCoordonnee().getY() - objectif.getY());
        return -etat.getCout() - distance / 10.0;
    }

    private double getMaxQ(int indexEtat) {
        return Arrays.stream(qTable[indexEtat]).max().orElse(0);
    }

    private int getMaxQAction(int indexEtat) {
        double max = qTable[indexEtat][0];
        int action = 0;
        for (int i = 1; i < 4; i++) {
            if (qTable[indexEtat][i] > max) {
                max = qTable[indexEtat][i];
                action = i;
            }
        }
        return action;
    }

    public void genererCheminOptimal() {
        cheminOptimal.clear();
        personnage.setPosition(new Coordonnee(positionInitiale.getX(), positionInitiale.getY()));
        Cellule etat = grille.getCellule(personnage.getX(), personnage.getY());
        cheminOptimal.add(etat);
        coutTotal = etat.getCout();

        while (!etat.getCoordonnee().equals(objectif)) {
            int index = coordToIndex(etat.getCoordonnee());
            int action = getMaxQAction(index);
            Cellule prochain = executerAction(action);

            if (prochain == null) break;

            cheminOptimal.add(prochain);
            coutTotal += prochain.getCout();
            personnage.setPosition(prochain.getCoordonnee());
            etat = prochain;
        }
    }

    public void reinitialiser() {
        for (double[] ligne : qTable) {
            Arrays.fill(ligne, 0);
        }
        personnage.setPosition(new Coordonnee(positionInitiale.getX(), positionInitiale.getY()));
        cheminOptimal.clear();
        cheminsExplores.clear();
        coutTotal = 0.0;
    }

    public double[][] getQTable() {
        return qTable;
    }

    public ArrayList<Cellule> getCheminOptimal() {
        return cheminOptimal;
    }

    public double getCoutTotal() {
        return coutTotal;
    }

    public int getIterations() {
        return iterations;
    }

    public Set<List<Coordonnee>> getCheminsExplores() {
        return cheminsExplores;
    }
}
