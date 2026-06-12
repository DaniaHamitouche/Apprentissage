package data;

public class Coup {
    private int piecesRetirees;

    public Coup(int piecesRetirees) {
        this.piecesRetirees = piecesRetirees;
    }

    public int getPiecesRetirees() {
        return piecesRetirees;
    }

    @Override
    public String toString() {
        return "Retirer " + piecesRetirees + " pièces";
    }
}