package cloneposition;

import cloneposition.listeners.*;
import cloneposition.ui_control.CloneObserverUI;
import cloneposition.ui_objects.Clone;
import javax.swing.*;

public class CloneObserverMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create the bad guy
            Clone clone = new Clone();
            CloneObserverUI ui = new CloneObserverUI(clone);

            // Make you the observer of the clone's position
            ClonePositionChangeListener you = new ClonePositionChangeListener(ui.getBattlePanel());
            clone.addPropertyChangeListener(you);
        });//.
    }
}
