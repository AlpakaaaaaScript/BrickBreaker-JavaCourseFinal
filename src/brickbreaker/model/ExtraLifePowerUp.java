package brickbreaker.model;

import java.awt.Color;

/**
 * Power-up that gives the player an extra life when collected.
 * Change the display color or size below if you want a different look.
 */
public class ExtraLifePowerUp extends PowerUp {
    private static final int W = 24;
    private static final int H = 14;
    private static final int FALL_SPEED = 2;

    public ExtraLifePowerUp(int x, int y, int panelHeight) {
        super(x, y, W, H, FALL_SPEED, Color.MAGENTA, panelHeight);
    }

    @Override
    public void apply(GameState state) {
        // addLife(): increases the player's lives by one
        state.addLife();
    }
}
