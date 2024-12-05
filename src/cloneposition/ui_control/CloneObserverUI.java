package cloneposition.ui_control;

import javax.swing.*;

import cloneposition.listeners.CloneKeyListener;
import cloneposition.ui_objects.Clone;

import java.awt.*;

public class CloneObserverUI extends JFrame {
    private final BattlePanel battlePanel;
    // private final ClonePositionChangeListener positionChangeListener;

    public CloneObserverUI(Clone clone) {
        setTitle("Clone Position Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create the start/stop button and the battle panel
        StartStopCloneButton startStopButton = new StartStopCloneButton(clone);
        battlePanel = new BattlePanel();

        // Add the toggle start/stop button and then battle panel
        add(startStopButton.getButton(), BorderLayout.NORTH);
        add(battlePanel, BorderLayout.CENTER);

        // create and add listeners for the space key
        addKeyListener(new CloneKeyListener(battlePanel));

        setFocusable(true);
        setVisible(true);
    }

    public BattlePanel getBattlePanel() {
        return battlePanel;
    }

}
