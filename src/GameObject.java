<<<<<<< HEAD
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public abstract class GameObject {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected String imagePath;
    protected BufferedImage image;

    public void update() {}

    public void getObjectImage() {
        try {
            this.image = ImageIO.read(getClass().getResourceAsStream(this.imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void render(Graphics2D g2) {
        g2.drawImage(image, x, y, width, height, null);
    }
=======
public abstract class GameObject {
    private float x;
    private float y;
    private int width;
    private int height;

    public void update() {}

    public void render() {}
>>>>>>> main
}
