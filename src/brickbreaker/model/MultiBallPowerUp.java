package brickbreaker.model;

import java.awt.Color;

/**
 * Power-up that spawns extra balls when collected.
 * To change how many balls appear, edit the number in `apply()` below.
 */
public class MultiBallPowerUp extends PowerUp {
    private static final int FALL_SPEED = 2;

    public MultiBallPowerUp(int x, int y, int size, int panelHeight) {
        // size * 2 sets the drawn width/height; Color.CYAN is the display color
        super(x, y, size * 2, size * 2, FALL_SPEED, Color.CYAN, panelHeight);
    }

    @Override
    public void apply(GameState state) {
        // spawnExtraBalls(n): change n to more/less extra balls (currently 20)
        state.spawnExtraBalls(20);
    }
}
