package brickbreaker.model;

import java.util.Random;

/** Creates a random power-up at the given brick center. */
public final class PowerUpFactory {
    private static final Random RAND = new Random();

    public static PowerUp createRandom(int centerX, int centerY, int panelHeight) {
        int ballRadius = brickbreaker.model.GameState.BALL_RADIUS;
        int x = centerX - ballRadius;
        int y = centerY;
        // type chooses which power-up to create. Change the bound or mapping
        // below to adjust probabilities or add more types.
        int type = RAND.nextInt(3); // 0=MultiBall, 1=PaddleExpand, 2=FireBall
        switch (type) {
            case 0: return new MultiBallPowerUp(x, y, ballRadius, panelHeight);
            case 1: return new PaddleExpandPowerUp(x, y, ballRadius, panelHeight);
            default: return new FireBallPowerUp(x, y, ballRadius, panelHeight);
        }
    }
}
