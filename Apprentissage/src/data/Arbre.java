package data;

import process.VisiteurArbre;

public interface Arbre {
    EtatJeu getEtat();
    Coup getCoup();
    java.util.ArrayList<Arbre> getEnfants();
    int getValeur();
    void setValeur(int valeur);
    <T> T accepter(VisiteurArbre<T> visiteur);
}