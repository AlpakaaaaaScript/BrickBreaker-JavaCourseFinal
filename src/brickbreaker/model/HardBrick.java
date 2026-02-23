package brickbreaker.model;

import java.awt.Color;

/** Brick that requires 2 hits to destroy. Color changes when hit once (cracked). */
public class HardBrick extends Brick {
    private static final Color FULL = new Color(255, 140, 0);   // orange
    private static final Color CRACKED = new Color(200, 80, 0); // dark orange / red-brown

    public HardBrick(int x, int y, int width, int height, boolean dropsPowerUp) {
        super(x, y, width, height, 2, FULL, dropsPowerUp);
    }

    @Override
    public Color getDisplayColor() {
        return getHealth() == 1 ? CRACKED : FULL;
    }
}
