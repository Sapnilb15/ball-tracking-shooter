package cloneposition.listeners;

import javax.swing.*;

import cloneposition.ui_objects.Clone;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class StartStopCloneActionListener implements ActionListener {
    private Timer timer;
    private final Random random;
    private final int[] direction;
    private final Clone clone;
    private final JToggleButton button;

    public StartStopCloneActionListener(Clone clone, JToggleButton button) {
        this.timer = null; // Initialize as null
        this.random = new Random();
        this.direction = new int[] { 1, 1 }; // direction[0] for X, direction[1] for Y (1: increasing, -1: decreasing)
        this.clone = clone;
        this.button = button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (button.isSelected()) {
            button.setText("Stop Clone");

            // Create a new Timer instance when starting
            timer = new Timer();

            // Schedule random coordinate updates
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    int currentX = (int) clone.getXCoordinate();
                    int currentY = (int) clone.getYCoordinate();

                    // Update X coordinate
                    int deltaX = random.nextInt(10) + 1; // Random step between 1 and 10
                    if (currentX + deltaX * direction[0] > 600 || currentX + deltaX * direction[0] < 0) {
                        direction[0] *= -1; // Reverse direction
                    }
                    clone.setXCoordinate(currentX + deltaX * direction[0]);

                    // Update Y coordinate
                    int deltaY = random.nextInt(10) + 1; // Random step between 1 and 10
                    if (currentY + deltaY * direction[1] > 400 || currentY + deltaY * direction[1] < 0) {
                        direction[1] *= -1; // Reverse direction
                    }
                    clone.setYCoordinate(currentY + deltaY * direction[1]);
                }
            }, 0, 100); // Update every 100ms
        } else {
            button.setText("Start Clone");

            // Stop random updates
            if (timer != null) {
                timer.cancel();
                timer.purge();
                timer = null; // Clear the reference to allow creating a new Timer
            }
        }
    }
}
