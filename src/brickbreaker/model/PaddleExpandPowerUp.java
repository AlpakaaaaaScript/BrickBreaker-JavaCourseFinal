package brickbreaker.model;

import java.awt.Color;

/** Power-up that widens the paddle for 15 seconds. */
public class PaddleExpandPowerUp extends PowerUp {
    private static final int W = 24;
    private static final int FALL_SPEED = 2;
    private static final long DURATION_MS = 15000; // 15 seconds

    public PaddleExpandPowerUp(int x, int y, int size, int panelHeight) {
        super(x, y, size * 2, size * 2, FALL_SPEED, Color.GREEN, panelHeight);
    }

    @Override
    public void apply(GameState state) {
        Paddle paddle = state.getPaddle();
        long newUntil = Math.max(System.currentTimeMillis() + DURATION_MS, paddle.getWidenedUntil());
        paddle.setWidenedUntil(newUntil);
    }
}
