package data;

import java.util.ArrayList;
import process.VisiteurArbre;

public class Noeud implements Arbre {
    private EtatJeu etat;           
    private Coup coup;              
    private ArrayList<Arbre> enfants; 
    private int valeur;             

    public Noeud(EtatJeu etat, Coup coup) {
        this.etat = etat;
        this.coup = coup;
        this.enfants = new ArrayList<>();
        this.valeur = 0;
    }

    @Override
    public EtatJeu getEtat() {
        return etat;
    }

    @Override
    public Coup getCoup() {
        return coup;
    }

    @Override
    public ArrayList<Arbre> getEnfants() {
        return enfants;
    }

    @Override
    public int getValeur() {
        return valeur;
    }

    @Override
    public void setValeur(int valeur) {
        this.valeur = valeur;
    }

    public void ajouterEnfant(Arbre enfant) {
        enfants.add(enfant);
    }

    @Override
    public <T> T accepter(VisiteurArbre<T> visiteur) {
        return visiteur.visiter(this);
    }

    @Override
    public String toString() {
        return "Noeud [pieces=" + etat.getPiecesRestantes() + ", tourJ1=" + etat.estTourJoueur1() + ", valeur=" + valeur + "]";
    }
}