package cloneposition.listeners;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.Timer;

import cloneposition.ui_control.BattlePanel;

public class CloneKeyListener extends KeyAdapter {
    private final BattlePanel drawingPanel;
    private Timer fireTimer;

    public CloneKeyListener(BattlePanel drawingPanel) {
        this.drawingPanel = drawingPanel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && (fireTimer == null || !fireTimer.isRunning())) {
            fireTimer = new Timer(10, event -> drawingPanel.fireProjectile());
            fireTimer.start();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && fireTimer != null) {
            fireTimer.stop();
        }
    }
}
