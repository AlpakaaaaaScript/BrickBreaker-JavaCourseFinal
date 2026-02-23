package brickbreaker.model;

import java.awt.Rectangle;

/**
 * Represents the player's paddle. Supports temporary width modifier for power-ups.
 */
public class Paddle implements Drawable {
    private int x;
    private final int y;
    private int width;
    private final int height;
    private final int baseWidth;
    private final int panelWidth;
    private long widenedUntil; // 0 = not widened
    private double widenMultiplier = 1.0;

    public Paddle(int x, int y, int width, int height, int panelWidth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.baseWidth = width;
        this.height = height;
        this.panelWidth = panelWidth;
        this.widenedUntil = 0;
    }

    public void moveLeft(int amount) {
        // Move paddle left but keep it inside the left edge of the panel.
        x = Math.max(0, x - amount);
    }

    public void moveRight(int amount) {
        // Move paddle right but don't go past the panel's right edge.
        x = Math.min(panelWidth - getCurrentWidth(), x + amount);
    }

    /** Returns current width (expanded if power-up active). */
    public int getCurrentWidth() {
        // If the paddle is currently widened by a power-up, return the larger width.
        if (widenedUntil > 0 && System.currentTimeMillis() < widenedUntil) {
            return (int) (baseWidth * widenMultiplier);
        }
        // Otherwise reset widen state and return the normal base width.
        widenMultiplier = 1.0;
        widenedUntil = 0;
        return baseWidth;
    }

    public void updateWidthFromPosition() {
        // Synchronize `width` field with current power-up widened state.
        this.width = getCurrentWidth();
    }

    public void setWidenedUntil(long until) {
        // Make the paddle wider until the given timestamp.
        this.widenedUntil = until;
        // Increase width multiplier (stacking expands a bit more).
        this.widenMultiplier += 2.5; //defualt 0.5
        // Prevent the paddle from becoming wider than the panel.
        if (this.widenMultiplier * baseWidth > panelWidth) {
            this.widenMultiplier = (double) panelWidth / baseWidth;
        }
    }

    public long getWidenedUntil() {
        return widenedUntil;
    }

    public int getPaddleExpandSecondsLeft() {
        // Return how many seconds are left for the paddle-expand power-up.
        if (widenedUntil <= 0 || System.currentTimeMillis() >= widenedUntil) return 0;
        return (int) Math.ceil((widenedUntil - System.currentTimeMillis()) / 1000.0);
    }

    public Rectangle getBounds() {
        // Update width first (in case power-up changed it), then return collision box.
        updateWidthFromPosition();
        return new Rectangle(x, y, width, height);
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public int getWidth() { return getCurrentWidth(); }
    public int getHeight() { return height; }
    public int getBaseWidth() { return baseWidth; }

    @Override
    public void draw(java.awt.Graphics2D g) {
        // Draw paddle as a rounded rectangle; width may be larger when powered-up.
        updateWidthFromPosition();
        g.setColor(new java.awt.Color(50, 205, 50)); // lime green
        g.fillRoundRect(x, y, width, height, 4, 4);
        g.setColor(java.awt.Color.WHITE);
        g.drawRoundRect(x, y, width, height, 4, 4);
    }
}
