package cloneposition.listeners;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import cloneposition.ui_control.BattlePanel;

public class ClonePositionChangeListener implements PropertyChangeListener {
    private int cloneX = 50; // Default starting position
    private int cloneY = 50;
    private final BattlePanel battlePanel;

    public ClonePositionChangeListener(BattlePanel battlePanel) {
        this.battlePanel = battlePanel;
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        String propertyName = evt.getPropertyName();
        Float newFloatValue = (Float) evt.getNewValue();
        int newValue = newFloatValue.intValue();

        // Update the clone's position
        if ("xCoordinate".equals(propertyName)) {
            updateClonePosition(newValue, cloneY);
        } else if ("yCoordinate".equals(propertyName)) {
            updateClonePosition(cloneX, newValue);
        }
    }

    public synchronized void updateClonePosition(int x, int y) {
        battlePanel.setCloneX(x);
        battlePanel.setCloneY(y);
        battlePanel.repaint(); // Repaint the panel to update the icon's position
    }

    public int getCloneX() {
        return cloneX;
    }

    public int getCloneY() {
        return cloneY;
    }
}
