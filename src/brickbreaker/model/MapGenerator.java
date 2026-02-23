package brickbreaker.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Generates brick layouts and walls for each level. Power-up bricks are randomized across the map.
 */
public class MapGenerator {
    private static final int PADDING_LEFT = 80;
    private static final int PADDING_TOP = 50;
    private static final int TOTAL_BRICK_WIDTH = 540;
    private static final int TOTAL_BRICK_HEIGHT = 150;
    private static final Random RAND = new Random();

    private final List<Brick> bricks;
    private final List<Wall> walls;
    private final int rows;
    private final int cols;
    private final int brickWidth;
    private final int brickHeight;

    public MapGenerator(int rows, int cols) {
        this(rows, cols, 0);
    }

    public MapGenerator(int rows, int cols, int levelIndex) {
        this.rows = rows;
        this.cols = cols;
        this.brickWidth = TOTAL_BRICK_WIDTH / cols;
        this.brickHeight = TOTAL_BRICK_HEIGHT / rows;
        this.bricks = new ArrayList<>();
        this.walls = new ArrayList<>();
        generate(levelIndex);
    }

    private void generate(int levelIndex) {
        // Clear any previous layout and create a new randomized layout.
        bricks.clear();
        walls.clear();

        // Decide which cells will have power-up bricks (a few per level).
        int totalCells = rows * cols;
        int powerUpCount = Math.max(2, totalCells / 5);
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < totalCells; i++) indices.add(i);
        Collections.shuffle(indices, RAND);
        java.util.Set<Integer> powerUpIndices = new java.util.HashSet<>();
        for (int p = 0; p < powerUpCount; p++) {
            powerUpIndices.add(indices.get(p));
        }

        // Fill the grid row-by-row: choose Normal, Hard or PowerUp bricks.
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int brickX = j * brickWidth + PADDING_LEFT;
                int brickY = i * brickHeight + PADDING_TOP;
                int idx = i * cols + j;
                boolean isPowerUpCell = powerUpIndices.contains(idx);
                if (isPowerUpCell) {
                    // Special brick that drops a power-up when destroyed
                    bricks.add(new PowerUpBrick(brickX, brickY, brickWidth, brickHeight));
                } else if (RAND.nextBoolean()) {
                    // Hard brick: two hits to destroy
                    bricks.add(new HardBrick(brickX, brickY, brickWidth, brickHeight, false));
                } else {
                    // Normal brick: one hit to destroy
                    bricks.add(new NormalBrick(brickX, brickY, brickWidth, brickHeight, false));
                }
            }
        }
        // Add indestructible walls that make navigation trickier for later levels
        generateWalls(levelIndex);
    }

    private void generateWalls(int levelIndex) {
        int bw = brickWidth;
        int bh = brickHeight;
        int left = PADDING_LEFT;
        int top = PADDING_TOP;
        int right = left + cols * bw;
        int bottom = top + rows * bh;

        if (levelIndex >= 1) {
            walls.add(new Wall(left + 2 * bw, top + 1 * bh, bw, bh));
            walls.add(new Wall(right - 3 * bw, top + 1 * bh, bw, bh));
        }
        if (levelIndex >= 2) {
            walls.add(new Wall(left + cols * bw / 2 - bw / 2, top + 2 * bh, bw, bh));
            walls.add(new Wall(left + 1 * bw, top + 3 * bh, bw, bh));
            walls.add(new Wall(right - 2 * bw, top + 3 * bh, bw, bh));
        }
        if (levelIndex >= 3) {
            walls.add(new Wall(left + 1 * bw, top + 1 * bh, bw, bh));
            walls.add(new Wall(right - 2 * bw, top + 1 * bh, bw, bh));
            walls.add(new Wall(left + 3 * bw, top + 3 * bh, bw, bh));
            walls.add(new Wall(right - 4 * bw, top + 3 * bh, bw, bh));
        }
        if (levelIndex >= 4) {
            for (int j = 1; j < cols - 1; j += 2) {
                walls.add(new Wall(left + j * bw, top + 2 * bh, bw, bh));
            }
        }

        // If any bricks overlap the wall positions remove them so walls are
        // drawn as solid indestructible blocks instead of bricks.
        for (Wall w : walls) {
            java.util.Iterator<Brick> it = bricks.iterator();
            while (it.hasNext()) {
                Brick b = it.next();
                if (b.getBounds().intersects(w.getBounds())) {
                    it.remove();
                }
            }
        }
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public int getBrickWidth() { return brickWidth; }
    public int getBrickHeight() { return brickHeight; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public int countRemaining() {
        int c = 0;
        for (Brick b : bricks) {
            if (!b.isDestroyed()) c++;
        }
        return c;
    }
}
