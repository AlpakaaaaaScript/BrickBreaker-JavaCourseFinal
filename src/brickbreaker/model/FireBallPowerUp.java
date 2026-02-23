package brickbreaker.model;

import java.awt.Color;

/**
 * Power-up that makes the next ball hit explode/one-shot a brick.
 * Currently implemented as a one-time effect. To change to a timed
 * effect, modify `GameState` to track an expiration time instead.
 */
public class FireBallPowerUp extends PowerUp {
    private static final int FALL_SPEED = 2;
    public FireBallPowerUp(int x, int y, int size, int panelHeight) {
        // orange color used to indicate fireball power-up
        super(x, y, size * 2, size * 2, FALL_SPEED, new Color(255, 100, 0), panelHeight);
    }

    @Override
    public void apply(GameState state) {
        // setFireBallNextHit(true) makes the next brick hit a one-shot
        state.setFireBallNextHit(true);
    }
}
