package brickbreaker.model;

import java.awt.Color;

/**
 * Brick with a distinct color that is the only type that can drop power-ups.
 */
public class PowerUpBrick extends Brick {
    private static final Color GOLD = new Color(255, 200, 50);

    public PowerUpBrick(int x, int y, int width, int height) {
        super(x, y, width, height, 1, GOLD, true); // always drops power-up
    }
}
