package process;

import data.Arbre;
import data.Noeud;

public class VisiteurMinMax implements VisiteurArbre<Integer> {
    @Override
    public Integer visiter(Noeud noeud) {
        if (noeud.getEnfants().isEmpty()) {
            return evaluer(noeud);
        }

        if (noeud.getEtat().estTourJoueur1()) { 
            int valeurMin = Integer.MAX_VALUE;
            for (Arbre enfant : noeud.getEnfants()) {
                valeurMin = Math.min(valeurMin, enfant.accepter(this));
            }
            noeud.setValeur(valeurMin);
            return valeurMin;
        } else { 
            int valeurMax = Integer.MIN_VALUE;
            for (Arbre enfant : noeud.getEnfants()) {
                valeurMax = Math.max(valeurMax, enfant.accepter(this));
            }
            noeud.setValeur(valeurMax);
            return valeurMax;
        }
    }

    private int evaluer(Noeud noeud) {
        int piecesRestantes = noeud.getEtat().getPiecesRestantes();
        if (piecesRestantes == 0) {

        	return noeud.getEtat().estTourJoueur1() ? -1 : 1;
        }

        int modulo = piecesRestantes % 4;
        if (!noeud.getEtat().estTourJoueur1()) { 
            if (modulo == 1) return 2; 
            return -2;
        } else {
            if (modulo == 1) return -2; 
            return 2; 
        }
    }
}