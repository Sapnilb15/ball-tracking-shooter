package cloneposition.ui_objects;

public class Projectile {
    private int x, y;
    private final double vx, vy;

    public Projectile(int x, int y, double vx, double vy) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void updatePosition() {
        x += vx;
        y += vy;
    }
}
