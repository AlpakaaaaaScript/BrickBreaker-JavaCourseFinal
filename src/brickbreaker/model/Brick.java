package brickbreaker.model;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Color;

/**
 * Abstract base class for bricks. Subclasses define hit behavior and appearance.
 * Supports polymorphism (NormalBrick, HardBrick) and optional power-up drop.
 */
public abstract class Brick implements Drawable {
    private int x;
    private int y;
    private final int width;
    private final int height;
    private int health;
    private final Color color;
    private final boolean dropsPowerUp;

    public Brick(int x, int y, int width, int height, int health, Color color, boolean dropsPowerUp) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;
        this.color = color;
        this.dropsPowerUp = dropsPowerUp;
    }

    /**
     * Called when ball hits this brick. Returns true if brick is destroyed.
     */
    public boolean hit() {
        health--;
        return health <= 0;
    }

    public boolean isDestroyed() {
        return health <= 0;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public boolean dropsPowerUp() {
        return dropsPowerUp;
    }

    public int getCenterX() { return x + width / 2; }
    public int getCenterY() { return y + height / 2; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getHealth() { return health; }
    public Color getColor() { return color; }

    /** Override in subclasses to show different color when damaged (e.g. HardBrick after one hit). */
    public Color getDisplayColor() {
        return color;
    }

    /** Fire ball: destroy in one hit. */
    public void forceDestroy() {
        health = 0;
    }

    @Override
    public void draw(Graphics2D g) {
        if (health <= 0) return;
        g.setColor(getDisplayColor());
        g.fillRect(x, y, width, height);
        g.setColor(Color.BLACK);
        g.setStroke(new java.awt.BasicStroke(2));
        g.drawRect(x, y, width, height);
        g.setStroke(new java.awt.BasicStroke(1));
    }
}
