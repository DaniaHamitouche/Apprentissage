package core;

import data.Arbre;
import data.Coup;
import data.EtatJeu;
import process.ConstructeurArbre;
import process.VisiteurMinMax;

public class GestionMinMax {
    private ConstructeurArbre constructeur;
    private VisiteurMinMax visiteur;

    public GestionMinMax(int profondeurMax) {
        this.constructeur = new ConstructeurArbre(profondeurMax);
        this.visiteur = new VisiteurMinMax();
    }

    public Coup trouverMeilleurCoup(EtatJeu etatInitial) {
        Arbre racine = constructeur.construireArbre(etatInitial);
        racine.accepter(visiteur);

        Coup meilleurCoup = null;
        int meilleureValeur = Integer.MIN_VALUE; 

        for (Arbre enfant : racine.getEnfants()) {
            int valeurEnfant = enfant.getValeur();
            if (valeurEnfant > meilleureValeur) {
                meilleureValeur = valeurEnfant;
                meilleurCoup = enfant.getCoup();
            }
        }
        return meilleurCoup != null ? meilleurCoup : new Coup(1); 
    }
}