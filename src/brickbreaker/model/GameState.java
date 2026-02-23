package brickbreaker.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Holds all game state: balls, paddle, bricks, power-ups, score, lives, level.
 */
public class GameState {
    private static final int PANEL_WIDTH = 900;
    private static final int PANEL_HEIGHT = 700;
    public static final int BALL_RADIUS = 18;
    private static final int PADDLE_Y = 650;
    private static final int PADDLE_BASE_WIDTH = 160;
    private static final int PADDLE_HEIGHT = 16;
    private static final int BALL_START_X = 120;
    private static final int BALL_START_Y = 350;
    private static final int BALL_DX = -5;
    private static final int BALL_DY = -6;

    private boolean fireBallNextHit; // one-time: next brick hit explodes, then deactivates
    private final Random random = new Random();
    private final List<Ball> balls;
    private Paddle paddle;
    private MapGenerator map;
    private final List<PowerUp> fallingPowerUps;
    private int score;
    private int lives;
    private int levelIndex;
    private boolean gameOver;
    private boolean levelWon;

    public GameState() {
        this.balls = new ArrayList<>();
        this.fallingPowerUps = new ArrayList<>();
        this.score = 0;
        this.lives = 3;
        this.levelIndex = 0;
        this.gameOver = false;
        this.levelWon = false;
        this.fireBallNextHit = false;
    }

    public void setFireBallNextHit(boolean active) { this.fireBallNextHit = active; }
    public boolean isFireBallActive() { return fireBallNextHit; }
    // setFireBallNextHit(true): next brick hit will be destroyed instantly.

    public int getPanelWidth() { return PANEL_WIDTH; }
    public int getPanelHeight() { return PANEL_HEIGHT; }

    public List<Ball> getBalls() { return balls; }
    public Paddle getPaddle() { return paddle; }
    public void setPaddle(Paddle paddle) { this.paddle = paddle; }
    public MapGenerator getMap() { return map; }
    public void setMap(MapGenerator map) { this.map = map; }
    public List<PowerUp> getFallingPowerUps() { return fallingPowerUps; }
    public int getScore() { return score; }
    public void addScore(int points) { this.score += points; }
    public int getLives() { return lives; }
    public void addLife() { this.lives++; }
    public void loseLife() { this.lives--; }
    public int getLevelIndex() { return levelIndex; }
    public void nextLevel() { this.levelIndex++; }
    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }
    public boolean isLevelWon() { return levelWon; }
    public void setLevelWon(boolean levelWon) { this.levelWon = levelWon; }

    public void addBall(Ball b) {
        balls.add(b);
    }

    public void removeBall(Ball b) {
        balls.remove(b);
    }

    public void addFallingPowerUp(PowerUp p) {
        fallingPowerUps.add(p);
    }

    public void removeFallingPowerUp(PowerUp p) {
        fallingPowerUps.remove(p);
    }

    public void removeBallsBelowPanel() {
        Iterator<Ball> it = balls.iterator();
        while (it.hasNext()) {
            if (it.next().isBelowPanel()) it.remove();
        }
    }

    public boolean noBallsLeft() {
        // True when there are no active balls in play.
        return balls.isEmpty();
    }

    /** Reset paddle and balls for current level (same bricks). */
    public void resetBallAndPaddle() {
        balls.clear();
        balls.add(createDefaultBall());
        if (paddle != null) {
            paddle.setX(PANEL_WIDTH / 2 - paddle.getBaseWidth() / 2);
            paddle.setWidenedUntil(0);
        }
    }

    /** Full level load: new map, reset ball and paddle. */
    public void loadLevel() {
        int rows = 4 + levelIndex;
        int cols = 8;
        if (levelIndex >= 2) cols = 9;
        if (levelIndex >= 4) rows = 5;
        map = new MapGenerator(rows, cols, levelIndex);
        fallingPowerUps.clear();
        paddle = new Paddle(PANEL_WIDTH / 2 - PADDLE_BASE_WIDTH / 2, PADDLE_Y, PADDLE_BASE_WIDTH, PADDLE_HEIGHT, PANEL_WIDTH);
        balls.clear();
        balls.add(createDefaultBall());
        levelWon = false;
    }

    private Ball createDefaultBall() {
        // Create a single default ball positioned near the paddle with default velocity.
        return new Ball(
            BALL_START_X,
            BALL_START_Y,
            BALL_DX,
            BALL_DY,
            BALL_RADIUS,
            PANEL_WIDTH,
            PANEL_HEIGHT,
            random.nextInt()
        );
    }

    public void spawnExtraBalls(int count) {
        // Spawn `count` new balls at the position of the first ball (or default position).
        Ball first = balls.isEmpty() ? null : balls.get(0);
        int px = first != null ? first.getX() : BALL_START_X;
        int py = first != null ? first.getY() : BALL_START_Y;
        boolean fireBallActive = isFireBallActive();
        // After creating extra balls consume any one-shot fireball flag.
        setFireBallNextHit(false);
        for (int i = 0; i < count; i++) {
            int dx = (i % 2 == 0) ? -3 : 3; // alternate left and right initial horizontal speed
            Ball newBall = new Ball(
                px,
                py,
                dx,
                BALL_DY,
                BALL_RADIUS,
                PANEL_WIDTH,
                PANEL_HEIGHT,
                random.nextInt()
            );
            // Note: fireball visual/effect handled elsewhere; extra balls are just added here.
            balls.add(newBall);
        }
    }

    /** Full restart from game over: score 0, lives 3, level 0. */
    public void fullRestart() {
        score = 0;
        lives = 3;
        levelIndex = 0;
        gameOver = false;
        levelWon = false;
        loadLevel();
    }
}
