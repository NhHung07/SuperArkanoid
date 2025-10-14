package main.entities;

import java.awt.*;

public class PowerUp extends MovableObject {
    private int type;
    private float duration;

    public static final int FAST_BALL_POWER_UP = 0;
    public static final int EXPAND_PADDLE_POWER_UP = 1;

    public PowerUp(int x, int y, int width, int height, String imagePath,
                 int type, float duration) {
        super(x, y, width, height, imagePath,0.4f, 90);
        this.type = type;
        this.duration = duration;
    }

    @Override
    public void render (Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(),null);
    }
}
