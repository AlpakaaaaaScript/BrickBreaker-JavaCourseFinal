package brickbreaker.model;

import java.awt.Color;

/** Single-hit brick. */
public class NormalBrick extends Brick {
    private static final Color NORMAL = new Color(220, 240, 255);

    public NormalBrick(int x, int y, int width, int height, boolean dropsPowerUp) {
        super(x, y, width, height, 1, NORMAL, dropsPowerUp);
    }
}
