package cloneposition.ui_control;

import cloneposition.ui_objects.Projectile;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class BattlePanel extends JPanel {
    private final List<Projectile> projectiles = new ArrayList<>();
    private int cloneX = 50, cloneY = 50;

    public BattlePanel() {
        // Timer for projectile movement
        new Timer(10, e -> updateProjectiles()).start();
    }

    public void setCloneX(int x) {
        cloneX = x;
    }

    public void setCloneY(int y) {
        cloneY = y;
    }

    public int getCloneX() {
        return cloneX;
    }

    public int getCloneY() {
        return cloneY;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Clear the panel
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw the clone icon (red circle)
        g.setColor(Color.RED);
        g.fillOval(cloneX - 10, cloneY - 10, 20, 20);

        // Draw the blue icon (center).
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        g.setColor(Color.BLUE);
        g.fillOval(centerX - 15, centerY - 15, 30, 30);

        // Draw projectiles
        g.setColor(Color.ORANGE);
        for (Projectile p : projectiles) {
            g.fillOval(p.getX() - 5, p.getY() - 5, 10, 10);
        }
    }

    public synchronized void fireProjectile() {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int dx = cloneX - centerX;
        int dy = cloneY - centerY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance == 0) distance = 0.001;  
        double speed = 5; // Projectile speed
        double vx = (dx / distance) * speed;
        double vy = (dy / distance) * speed;

        projectiles.add(new Projectile(centerX, centerY, vx, vy));
        updateProjectiles();
    }

    private synchronized void updateProjectiles() {
        for (Projectile p : projectiles) {
            p.updatePosition();
        }
        projectiles.removeIf(p -> p.getX() < 0 || p.getY() < 0 || p.getX() > getWidth() || p.getY() > getHeight());
        repaint();
    }
}
