package data; 

import java.awt.Color;
import javax.swing.JPanel;

public class CelluleGrille extends JPanel {

	private static final long serialVersionUID = 1L;
	private TerrainType type;
    private boolean isStart;
    private boolean isGoal;

    public CelluleGrille() {
        this.type = TerrainType.PLAIN;
        this.isStart = false;
        this.isGoal = false;
        updateColor();
    }

    public TerrainType getType() {
        return type;
    }

    public void setType(TerrainType type) {
        this.type = type;
        updateColor();
    }

    public boolean isStart() {
        return isStart;
    }

    public void setStart(boolean start) {
        isStart = start;
        updateColor();
    }

    public boolean isGoal() {
        return isGoal;
    }

    public void setGoal(boolean goal) {
        isGoal = goal;
        updateColor();
    }

    private void updateColor() {
        if (isStart) {
            setBackground(Color.BLUE);
        } else if (isGoal) {
            setBackground(Color.RED);
        } else {
            setBackground(type.getColor());
        }
    }

}
