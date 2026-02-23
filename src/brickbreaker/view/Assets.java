package brickbreaker.view;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Loads optional sprite images for the game. If an image is missing, the game
 * falls back to drawing simple shapes.
 *
 * Place images in project folder "assets/" with these names (or use the
 * filenames from your attached icons; we try both short names and common patterns):
 * - ball_fire.png (fireball when Fire Ball is active)
 * - power_multiball.png, power_paddle.png, power_fire.png
 * - balls/*.png (any PNG in this subfolder is a possible normal ball skin)
 */
public final class Assets {
    public static final BufferedImage BALL;
    public static final BufferedImage BALL_FIRE;
    public static final BufferedImage[] BALL_VARIANTS;
    public static final BufferedImage POWER_MULTIBALL;
    public static final BufferedImage POWER_PADDLE;
    public static final BufferedImage POWER_FIRE;

    static {
        BALL_VARIANTS = loadBallVariants();
        BALL = load("assets/ball.png");
        BALL_FIRE = loadOrScan("assets/ball_fire.png", "fireball-falling", "8956d648");
        POWER_MULTIBALL = loadOrScan("assets/power_multiball.png", "Screenshot", "084331", "x3");
        POWER_PADDLE = loadOrScan("assets/power_paddle.png", "339105", "5d6daa29");
        POWER_FIRE = loadOrScan("assets/power_fire.png", "9af35772");
    }

    private Assets() {}

    /** Load ball images from assets/balls (any PNG in that folder). */
    private static BufferedImage[] loadBallVariants() {
        File dir = new File("assets/balls");
        if (!dir.isDirectory()) return new BufferedImage[0];
        String[] names = dir.list((d, name) -> name != null && name.toLowerCase().endsWith(".png"));
        if (names == null || names.length == 0) return new BufferedImage[0];
        Arrays.sort(names);
        List<BufferedImage> images = new ArrayList<>();
        for (String name : names) {
            BufferedImage img = load("assets/balls/" + name);
            if (img != null) images.add(img);
        }
        return images.toArray(new BufferedImage[0]);
    }

    /** Get ball image for a given skin id and fire state. */
    public static BufferedImage getBallImageForSkin(int skinId, boolean fireBall) {
        if (fireBall && BALL_FIRE != null) return BALL_FIRE;
        if (BALL_VARIANTS != null && BALL_VARIANTS.length > 0) {
            int idx = Math.floorMod(skinId, BALL_VARIANTS.length);
            return BALL_VARIANTS[idx];
        }
        return BALL;
    }

    private static BufferedImage load(String path) {
        try {
            File f = new File(path);
            if (f.exists()) return ImageIO.read(f);
            InputStream in = Assets.class.getResourceAsStream("/" + path);
            if (in != null) return ImageIO.read(in);
        } catch (Exception ignored) {
        }
        return null;
    }

    /** Load from path; if missing, try to find a file in assets/ whose name contains any of the keywords. */
    private static BufferedImage loadOrScan(String path, String... keywords) {
        BufferedImage img = load(path);
        if (img != null) return img;
        File dir = new File("assets");
        if (!dir.isDirectory()) return null;
        String[] list = dir.list((d, name) -> name != null && name.toLowerCase().endsWith(".png"));
        if (list == null) return null;
        for (String name : list) {
            String lower = name.toLowerCase();
            for (String kw : keywords) if (lower.contains(kw.toLowerCase())) {
                img = load("assets/" + name);
                if (img != null) return img;
                break;
            }
        }
        return null;
    }
}

