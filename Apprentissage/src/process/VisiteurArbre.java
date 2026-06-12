package process;

import data.Noeud;

public interface VisiteurArbre<T> {
    T visiter(Noeud noeud);
}