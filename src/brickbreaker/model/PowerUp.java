package brickbreaker.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 * Abstract base for power-ups that fall and can be collected by the paddle.
 * Polymorphism: each subclass implements apply(GameState) differently.
 */
public abstract class PowerUp implements Drawable {
    // x,y: top-left position of the falling power-up
    // width,height: size of the power-up box
    // fallSpeed: how many pixels it moves down each frame
    // panelHeight: used to tell when power-up fell off screen
    private int x;
    private int y;
    private final int width;
    private final int height;
    private final int fallSpeed;
    private final Color color;
    private final int panelHeight;

    public PowerUp(int x, int y, int width, int height, int fallSpeed, Color color, int panelHeight) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.fallSpeed = fallSpeed;
        this.color = color;
        this.panelHeight = panelHeight;
    }

    public void update() {
        y += fallSpeed;
    }

    public boolean isBelowPanel() {
        return y > panelHeight;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    /** Apply effect to game state. Called when collected by paddle. */
    public abstract void apply(GameState state);

    @Override
    public void draw(Graphics2D g) {
        // Simple colored rectangle for the power-up; can be replaced by an image.
        g.setColor(color);
        g.fillRect(x, y, width, height);
        g.setColor(Color.WHITE);
        g.drawRect(x, y, width, height);
    }
}
