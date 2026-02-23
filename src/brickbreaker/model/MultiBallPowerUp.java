package brickbreaker.model;

import java.awt.Color;

/** Power-up that spawns 2 extra balls. */
public class MultiBallPowerUp extends PowerUp {
    private static final int FALL_SPEED = 2;

    public MultiBallPowerUp(int x, int y, int size, int panelHeight) {
        super(x, y, size * 2, size * 2, FALL_SPEED, Color.CYAN, panelHeight);
    }

    @Override
    public void apply(GameState state) {
        state.spawnExtraBalls(2);
    }
}
