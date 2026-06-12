package process;

import data.Grille;
import data.TerrainType;
import data.CelluleTerrain;
import java.util.Random;

public class TerrainManager {

    public static void assignerTerrainsAleatoires(Grille grille, int pourcentagePlaine, int pourcentageForet, int pourcentageMontagne, int pourcentageLac) {
        Random random = new Random();
        int taille = grille.getTaille();

        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (!grille.estObstacle(i, j) && !(i == 0 && j == 0) && !(i == taille - 1 && j == taille - 1)) {
                    int rand = random.nextInt(100);
                    CelluleTerrain cellule = (CelluleTerrain) grille.getCellule(i, j);
                    if (rand < pourcentagePlaine) {
                        cellule.setTerrain(TerrainType.PLAIN);
                    } else if (rand < pourcentagePlaine + pourcentageForet) {
                        cellule.setTerrain(TerrainType.FOREST);
                    } else if (rand < pourcentagePlaine + pourcentageForet + pourcentageMontagne) {
                        cellule.setTerrain(TerrainType.MOUNTAIN);
                    } else {
                        cellule.setTerrain(TerrainType.LAKE);
                    }
                }
            }
        }
    }

    public static void assignerTerrainManuel(Grille grille, String coords, TerrainType terrain) {
        String[] coordPairs = coords.split(";");
        for (String pair : coordPairs) {
            String[] xy = pair.split(",");
            int x = Integer.parseInt(xy[0].trim());
            int y = Integer.parseInt(xy[1].trim());

            if (grille.isValid(x, y) && !grille.estObstacle(x, y)) {
                CelluleTerrain cellule = (CelluleTerrain) grille.getCellule(x, y);
                cellule.setTerrain(terrain);
            } else {
                System.out.println("Coordonnée invalide pour terrain: (" + x + ", " + y + ")");
            }
        }
    }
}