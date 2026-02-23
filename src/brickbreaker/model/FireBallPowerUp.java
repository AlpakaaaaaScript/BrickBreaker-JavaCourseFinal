package brickbreaker.model;

import java.awt.Color;

/** Power-up that makes the ball destroy any brick in one hit for a duration. */
public class FireBallPowerUp extends PowerUp {
    private static final int FALL_SPEED = 2;
    public FireBallPowerUp(int x, int y, int size, int panelHeight) {
        super(x, y, size * 2, size * 2, FALL_SPEED, new Color(255, 100, 0), panelHeight);
    }

    @Override
    public void apply(GameState state) {
        state.setFireBallNextHit(true); // one-time: next brick hit will explode
    }
}
