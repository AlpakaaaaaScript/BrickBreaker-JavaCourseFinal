package brickbreaker.model;

import java.awt.Graphics2D;

/**
 * Interface for objects that can be drawn on the game panel.
 * Supports polymorphism for bricks, balls, paddle, and power-ups.
 */
public interface Drawable {
    void draw(Graphics2D g);
}
