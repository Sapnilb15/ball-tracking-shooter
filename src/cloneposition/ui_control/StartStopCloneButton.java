package cloneposition.ui_control;

import javax.swing.*;

import cloneposition.listeners.StartStopCloneActionListener;
import cloneposition.ui_objects.Clone;

public class StartStopCloneButton {
    private final JToggleButton button;

    public StartStopCloneButton(Clone clone) {
        this.button = new JToggleButton("Start Clone");

        this.button.setFocusable(false);

        // Add action listener for the button
        this.button.addActionListener(new StartStopCloneActionListener(clone, button));
    }

    public JToggleButton getButton() {
        return button;
    }
}
