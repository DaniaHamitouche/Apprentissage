package process;

import data.Arbre;
import data.Coup;
import data.EtatJeu;
import data.Noeud;
import java.util.ArrayList;

public class ConstructeurArbre {
    private int profondeurMax;

    public ConstructeurArbre(int profondeurMax) {
        this.profondeurMax = profondeurMax;
    }

    public Arbre construireArbre(EtatJeu etatInitial) {
        Noeud racine = new Noeud(etatInitial, null);
        etendreNoeud(racine, profondeurMax);
        return racine;
    }

    private void etendreNoeud(Noeud noeud, int profondeur) {
        if (profondeur == 0 || noeud.getEtat().getPiecesRestantes() <= 0) {
            return;
        }

        ArrayList<Coup> coupsPossibles = genererCoups(noeud.getEtat());
        for (Coup coup : coupsPossibles) {
            EtatJeu nouvelEtat = noeud.getEtat().appliquerCoup(coup);
            Noeud enfant = new Noeud(nouvelEtat, coup);
            noeud.ajouterEnfant(enfant);
            etendreNoeud(enfant, profondeur - 1);
        }
    }

    private ArrayList<Coup> genererCoups(EtatJeu etat) {
        ArrayList<Coup> coups = new ArrayList<>();
        int restantes = etat.getPiecesRestantes();
        for (int i = 1; i <= 3 && i <= restantes; i++) {
            coups.add(new Coup(i));
        }
        return coups;
    }
}