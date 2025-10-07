import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public abstract class GameObject {
    private int x;
    private int y;
    private int width;
    private int height;
    private String imagePath;
    private BufferedImage image;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void addToX(int x) {
        this.x += x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void addToY(int y) {
        this.y += y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public String getImagePath() {
        return imagePath;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void update() {}


    /**
     * read image from imagePath.
     */
    public void getObjectImage() {
        try {
            this.image = ImageIO.read(getClass().getResourceAsStream(this.imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * draw image on screen.
     * @param g2 is draw window
     */
    public void render(Graphics2D g2) {
        g2.drawImage(image, x, y, width, height, null);
    }
}

