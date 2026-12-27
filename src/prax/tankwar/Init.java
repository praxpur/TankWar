package prax.tankwar;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public class Init {
    static Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int MAP_WIDTH = screen.width;
    public static final int MAP_HEIGHT = screen.height;

    public static final int TANK_SIZE = 48;
    public static final int BOMB_SIZE = 12;
    public static final int TRENCH_SIZE = 40;
    public static final int EXPLOSION_SIZE = 64;

    public static final BufferedImage TITLE_IMG = loadImage("title.png");
    public static final BufferedImage BOMB_IMG = loadImage("bomb.png");
    public static final BufferedImage TRENCH_IMG = loadImage("trench.png");
    public static final BufferedImage EXPLOSION_IMG = loadImage("explosion.png");
    public static final BufferedImage[] PLAYER_IMGS = {
            loadImage("0.png"),
            loadImage("1.png"),
            loadImage("2.png"),
            loadImage("3.png")
    };
    public static final BufferedImage[] ENEMY_IMGS = {
            loadImage("4.png"),
            loadImage("5.png"),
            loadImage("6.png"),
            loadImage("7.png")
    };

    public static BufferedImage loadImage(String name) {
        try {
            // static 方法不能用 getClass()
            URL resource = Panel.class.getResource("/assets/" + name);
            if (resource == null) {
                resource = Panel.class.getResource("/" + name);
            }
            if (resource != null) {
                return ImageIO.read(resource);
            }
            File file = new File("assets", name);
            if (file.exists()) {
                return ImageIO.read(file);
            }
            return null;
        } catch (IOException e) {
            return null;
        }
    }
}
