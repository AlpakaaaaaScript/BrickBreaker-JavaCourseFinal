package brickbreaker.model;

import java.awt.Rectangle;

/**
 * Represents the ball in the game. Encapsulates position, velocity, and size.
 */
public class Ball implements Drawable {
    private int x;
    private int y;
    private int dx;
    private int dy;
    private final int radius;
    private final int panelWidth;
    private final int panelHeight;
    private int skinId; // which ball icon to use

    public Ball(int x, int y, int dx, int dy, int radius, int panelWidth, int panelHeight) {
        this(x, y, dx, dy, radius, panelWidth, panelHeight, 0);
    }

    public Ball(int x, int y, int dx, int dy, int radius, int panelWidth, int panelHeight, int skinId) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
        this.radius = radius;
        this.panelWidth = panelWidth;
        this.panelHeight = panelHeight;
        this.skinId = skinId;
    }

    public void move() {
        // Move the ball by its velocity. Called every game tick.
        x += dx;
        y += dy;
    }

    public void reverseX() {
        // Flip horizontal direction when hitting a vertical surface.
        this.dx = -dx;
    }

    public void reverseY() {
        // Flip vertical direction when hitting a horizontal surface.
        this.dy = -dy;
    }

    public Rectangle getBounds() {
        int d = radius * 2;
        return new Rectangle(x, y, d, d);
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public int getDx() { return dx; }
    public void setDx(int dx) { this.dx = dx; }
    public int getDy() { return dy; }
    public void setDy(int dy) { this.dy = dy; }
    public int getRadius() { return radius; }
    public int getSkinId() { return skinId; }
    public void setSkinId(int skinId) { this.skinId = skinId; }

    public boolean isBelowPanel() {
        // True when the ball has fallen below the bottom of the game panel.
        return y > panelHeight;
    }

    /** Draw with optional fire effect (orange glow). */
    public void draw(java.awt.Graphics2D g, boolean fireBall) {
        // Draw the ball. If `fireBall` is true show an orange glow.
        if (fireBall) {
            g.setColor(new java.awt.Color(255, 180, 50));
            g.fillOval(x - 2, y - 2, radius * 2 + 4, radius * 2 + 4);
            g.setColor(new java.awt.Color(255, 100, 0));
        } else {
            g.setColor(java.awt.Color.RED);
        }
        g.fillOval(x, y, radius * 2, radius * 2);
        g.setColor(java.awt.Color.WHITE);
        g.fillOval(x + radius / 2, y + radius / 2, radius / 2, radius / 2);
    }

    @Override
    public void draw(java.awt.Graphics2D g) {
        draw(g, false);
    }
}
