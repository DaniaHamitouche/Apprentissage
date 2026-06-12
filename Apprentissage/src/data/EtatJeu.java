package data;

public class EtatJeu {
    private int piecesRestantes;
    private boolean tourJoueur1;

    public EtatJeu(int piecesRestantes, boolean tourJoueur1) {
        this.piecesRestantes = piecesRestantes;
        this.tourJoueur1 = tourJoueur1;
    }

    public int getPiecesRestantes() {
        return piecesRestantes;
    }

    public boolean isTourJoueur1() {
		return tourJoueur1;
	}

	public void setTourJoueur1(boolean tourJoueur1) {
		this.tourJoueur1 = tourJoueur1;
	}

	public void setPiecesRestantes(int piecesRestantes) {
		this.piecesRestantes = piecesRestantes;
	}

	public boolean estTourJoueur1() {
        return tourJoueur1;
    }

    public EtatJeu cloner() {
        return new EtatJeu(piecesRestantes, tourJoueur1);
    }

    public EtatJeu appliquerCoup(Coup coup) {
        int nouvellesPieces = piecesRestantes - coup.getPiecesRetirees();
        return new EtatJeu(nouvellesPieces, !tourJoueur1);
    }
}