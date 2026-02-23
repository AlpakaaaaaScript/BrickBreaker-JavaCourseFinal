package brickbreaker.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.Iterator;

import javax.swing.JPanel;
import javax.swing.Timer;

import brickbreaker.model.Ball;
import brickbreaker.model.Brick;
import brickbreaker.model.FireBallPowerUp;
import brickbreaker.model.GameState;
import brickbreaker.model.MultiBallPowerUp;
import brickbreaker.model.Paddle;
import brickbreaker.model.PaddleExpandPowerUp;
import brickbreaker.model.PowerUp;
import brickbreaker.model.PowerUpFactory;
import brickbreaker.model.Wall;

/**
 * Main game panel: rendering and game loop (Timer + KeyListener).
 * Handles ball movement, paddle/brick/wall collisions, power-ups, lives, levels.
 */
public class GamePanel extends JPanel implements KeyListener, ActionListener {
    private static final int DELAY_MS = 8;
    private static final int PADDLE_MOVE = 18;
    private static final int SCORE_PER_BRICK = 5;
    private static final int SCORE_PER_HARD_HIT = 3;

    private final GameState state;
    private final Timer timer;
    private boolean play;

    public GamePanel() {
        state = new GameState();
        state.loadLevel();
        play = false;
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(DELAY_MS, this);
        timer.start();
    }

    /** Reset game when starting from the main menu. */
    public void resetFromMenu() {
        state.fullRestart();
        play = false;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw background and level elements (walls + bricks)
        // This method only draws; it does not update game state.

        int w = state.getPanelWidth();
        int h = state.getPanelHeight();

        java.awt.GradientPaint bg = new java.awt.GradientPaint(0, 0, new Color(20, 25, 45), w, h, new Color(10, 12, 25));
        g2.setPaint(bg);
        g2.fillRect(0, 0, w + 10, h + 10);

        if (state.getMap() != null) {
            for (Wall wall : state.getMap().getWalls()) {
                wall.draw(g2);
            }
            for (Brick b : state.getMap().getBricks()) {
                if (!b.isDestroyed()) b.draw(g2);
            }
        }

        g2.setColor(new Color(255, 200, 50));
        g2.fillRect(0, 0, 4, h);
        g2.fillRect(0, 0, w, 4);
        g2.fillRect(w - 4, 0, 4, h);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 22));
        g2.drawString("Score: " + state.getScore(), 15, 28);
        g2.drawString("Lives: " + state.getLives(), 15, 52);
        g2.drawString("Level: " + (state.getLevelIndex() + 1), w - 160, 28);

        int paddleExpandSec = state.getPaddle() != null ? state.getPaddle().getPaddleExpandSecondsLeft() : 0;
        if (paddleExpandSec > 0) {
            g2.setColor(new Color(255, 220, 100));
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            g2.drawString("Paddle Expand: " + paddleExpandSec + "s", w / 2 - 85, 28);
        }
        if (state.isFireBallActive()) {
            g2.setColor(new Color(255, 150, 50));
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            g2.drawString("Fire Ball: next hit!", w / 2 - 60, 52);
        }

        if (state.getPaddle() != null) state.getPaddle().draw(g2);
        boolean fireBall = state.isFireBallActive();
        for (Ball b : state.getBalls()) {
            BufferedImage ballImg = Assets.getBallImageForSkin(b.getSkinId(), fireBall);
            if (ballImg != null) {
                int d = b.getRadius() * 2;
                g2.drawImage(ballImg, b.getX(), b.getY(), d, d, null);
            } else {
                b.draw(g2, fireBall);
            }
        }
        for (PowerUp p : state.getFallingPowerUps()) {
            BufferedImage img = null;
            if (p instanceof MultiBallPowerUp) img = Assets.POWER_MULTIBALL;
            else if (p instanceof PaddleExpandPowerUp) img = Assets.POWER_PADDLE;
            else if (p instanceof FireBallPowerUp) img = Assets.POWER_FIRE;

            if (img != null) {
                g2.drawImage(img, p.getX(), p.getY(), p.getWidth(), p.getHeight(), null);
            } else {
                p.draw(g2);
            }
        }

        // Overlay messages (level complete / game over) are drawn above all game objects

        if (state.isLevelWon()) {
            g2.setColor(new Color(100, 255, 130));
            g2.setFont(new Font("Arial", Font.BOLD, 28));
            String completeText = "Level Complete! Score: " + state.getScore();
            int completeWidth = g2.getFontMetrics().stringWidth(completeText);
            int completeX = (state.getPanelWidth() - completeWidth) / 2;
            g2.drawString(completeText, completeX, state.getPanelHeight() / 2);
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            String nextLevelText = "Press Enter for Next Level";
            int nextWidth = g2.getFontMetrics().stringWidth(nextLevelText);
            int nextX = (state.getPanelWidth() - nextWidth) / 2;
            g2.drawString(nextLevelText, nextX, state.getPanelHeight() / 2 + 40);
        }

        if (state.isGameOver()) {
            g2.setColor(new Color(255, 100, 100));
            g2.setFont(new Font("Arial", Font.BOLD, 28));
            String gameOverText = "Game Over. Score: " + state.getScore();
            int textWidth = g2.getFontMetrics().stringWidth(gameOverText);
            int centerX = (state.getPanelWidth() - textWidth) / 2;
            g2.drawString(gameOverText, centerX, state.getPanelHeight() / 2);
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            String restartText = "Press Enter to Restart";
            int restartWidth = g2.getFontMetrics().stringWidth(restartText);
            int restartX = (state.getPanelWidth() - restartWidth) / 2;
            g2.drawString(restartText, restartX, state.getPanelHeight() / 2 + 40);
        }

        g2.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        timer.start();
        // Main game loop tick: if not playing just repaint to show menu/overlay
        if (!play) {
            repaint();
            return;
        }

        if (state.isLevelWon()) {
            repaint();
            return;
        }

        if (state.isGameOver()) {
            repaint();
            return;
        }

        // Update paddle size (in case a power-up changed it) and prepare for collision checks
        Paddle paddle = state.getPaddle();
        if (paddle != null) paddle.updateWidthFromPosition();

        for (Ball ball : state.getBalls()) {
            // Move each ball by its velocity
            ball.move();

            Rectangle ballRect = ball.getBounds();
            // Ball <-> paddle collision: reflect Y; if hit near edges also flip X.
            if (ballRect.intersects(paddle.getBounds())) {
                ball.reverseY();
                int bx = ball.getX() + ball.getRadius();
                int px = paddle.getX();
                int pw = paddle.getCurrentWidth();
                if (bx <= px || bx >= px + pw) ball.reverseX();
                // Prevent ball stuck inside paddle: nudge above paddle
                if (ball.getY() + ball.getRadius() * 2 >= paddle.getY()) {
                    ball.setY(paddle.getY() - ball.getRadius() * 2 - 1);
                }
            }

            if (ball.getX() < 4) ball.reverseX();
            if (ball.getX() + ball.getRadius() * 2 > state.getPanelWidth() - 4) ball.reverseX();
            if (ball.getY() < 4) ball.reverseY();

            // Check collision with indestructible walls and reflect accordingly
            boolean hitWall = false;
            if (state.getMap() != null) {
                for (Wall wall : state.getMap().getWalls()) {
                    Rectangle wr = wall.getBounds();
                    if (!ballRect.intersects(wr)) continue;
                    int r = ball.getRadius();
                    int ballLeft = ball.getX(), ballRight = ball.getX() + 2 * r, ballTop = ball.getY(), ballBottom = ball.getY() + 2 * r;
                    int wallLeft = wr.x, wallRight = wr.x + wr.width, wallTop = wr.y, wallBottom = wr.y + wr.height;
                    int overlapX = Math.min(ballRight, wallRight) - Math.max(ballLeft, wallLeft);
                    int overlapY = Math.min(ballBottom, wallBottom) - Math.max(ballTop, wallTop);
                    if (overlapX <= 0 || overlapY <= 0) continue;
                    if (overlapX < overlapY) {
                        ball.reverseX();
                        if (ball.getX() + r < wr.x + wr.width / 2) {
                            ball.setX(wallLeft - 2 * r - 1);
                        } else {
                            ball.setX(wallRight + 1);
                        }
                    } else {
                        ball.reverseY();
                        if (ball.getY() + r < wr.y + wr.height / 2) {
                            ball.setY(wallTop - 2 * r - 1);
                        } else {
                            ball.setY(wallBottom + 1);
                        }
                    }
                    hitWall = true;
                    break;
                }
            }
            if (hitWall) continue;

            // Check collision with each brick: handle hit logic, scoring, and power-up spawn
            if (state.getMap() != null) {
                for (Brick brick : state.getMap().getBricks()) {
                    if (brick.isDestroyed()) continue;
                    Rectangle brickRect = brick.getBounds();
                    if (ballRect.intersects(brickRect)) {
                        boolean fireOneShot = state.isFireBallActive();
                        boolean destroyed;
                        if (fireOneShot) {
                            // Fireball: explode center and nearby bricks
                            explodeBricks(brick);
                            state.setFireBallNextHit(false); // consume one-shot
                            destroyed = true;
                        } else {
                            // Normal hit: reduce health; if destroyed, add score
                            destroyed = brick.hit();
                            if (destroyed) state.addScore(SCORE_PER_BRICK);
                            else state.addScore(SCORE_PER_HARD_HIT);
                            // If destroyed and brick is configured to drop a power-up, spawn one
                            if (destroyed && brick.dropsPowerUp()) {
                                PowerUp pu = PowerUpFactory.createRandom(brick.getCenterX(), brick.getCenterY(), state.getPanelHeight());
                                state.addFallingPowerUp(pu);
                            }
                        }
                        // Reflect ball depending on which side it hit
                        if (ball.getX() + ball.getRadius() * 2 - 1 <= brickRect.x || ball.getX() + 1 >= brickRect.x + brickRect.width) {
                            ball.reverseX();
                        } else {
                            ball.reverseY();
                        }
                        break;
                    }
                }
            }
        }

        // Update falling power-ups: move them down, remove if missed, or apply if collected
        for (Iterator<PowerUp> it = state.getFallingPowerUps().iterator(); it.hasNext(); ) {
            PowerUp pu = it.next();
            pu.update();
            if (pu.isBelowPanel()) {
                it.remove();
                continue;
            }
            if (paddle != null && pu.getBounds().intersects(paddle.getBounds())) {
                // When paddle catches power-up, apply its effect to game state
                pu.apply(state);
                it.remove();
            }
        }

        state.removeBallsBelowPanel();
        if (state.noBallsLeft()) {
            state.loseLife();
            if (state.getLives() <= 0) {
                state.setGameOver(true);
                play = false;
            } else {
                state.resetBallAndPaddle();
            }
        }

        if (state.getMap() != null && state.getMap().countRemaining() == 0) {
            state.setLevelWon(true);
            play = false;
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Keyboard controls: left/right to move, Enter to start/continue, etc.
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (state.getPaddle() != null) state.getPaddle().moveRight(PADDLE_MOVE);
            play = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (state.getPaddle() != null) state.getPaddle().moveLeft(PADDLE_MOVE);
            play = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (state.isGameOver()) {
                // Restart whole game from game over
                state.fullRestart();
                play = true;
            } else if (state.isLevelWon()) {
                // Advance to next level
                state.nextLevel();
                state.loadLevel();
                state.setLevelWon(false);
                play = true;
            } else if (!play && !state.isGameOver() && !state.isLevelWon()) {
                // Resume a paused or pre-started game
                play = true;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    /**
     * Fire ball explosion: destroy the hit brick and nearby bricks in a radius,
     * adding score and spawning power-ups for each destroyed brick.
     */
    private void explodeBricks(Brick center) {
        if (state.getMap() == null) return;
        int cx = center.getCenterX();
        int cy = center.getCenterY();
        int radius = state.getMap().getBrickHeight() * 2;
        int radiusSq = radius * radius;
        for (Brick b : state.getMap().getBricks()) {
            if (b.isDestroyed()) continue;
            int dx = b.getCenterX() - cx;
            int dy = b.getCenterY() - cy;
            if (dx * dx + dy * dy <= radiusSq) {
                b.forceDestroy();
                state.addScore(SCORE_PER_BRICK);
                if (b.dropsPowerUp()) {
                    PowerUp pu = PowerUpFactory.createRandom(b.getCenterX(), b.getCenterY(), state.getPanelHeight());
                    state.addFallingPowerUp(pu);
                }
            }
        }
    }
}
