package main.entities.PowerUp;
import main.core.Main;
import main.entities.GameObject;
import main.entities.MovableObject;
import main.entities.Paddle;
import main.physics.Collision;

import java.awt.*;

public abstract class PowerUp extends MovableObject implements Collision {
    private long duration;
    private int type;

    private final long DEFAULT_DURATION = 200 * Main.DEFAULT_FRAME_MS;
    private final static int DEFAULT_WIDTH = 30;
    private final static int DEFAULT_HEIGHT = 30;

    public static final int ExpandPaddle = 0;
    public static final int FastBall = 1;
    public static final int BigBall = 2;
    public static final int FASTPADDLE = 3;


    // --- Tạo ra Power Up với duration mặc định là 100 frames ---
    public PowerUp(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height, imagePath,0.4f, 90);
        this.duration = Main.DEFAULT_FRAME_MS * 360;
    }
    
    // --- Tạo ra Power Up 30x30 với duration mặc định 200 frames---
    public PowerUp(int x, int y, String imagePath) {
        super(x, y, DEFAULT_WIDTH, DEFAULT_HEIGHT, imagePath, 0.4f, 90);
        loadImage();
        this.duration = DEFAULT_DURATION;
    }

    // --- Tạo ra Power Up với duration mặc định là 200 frames ---
    public PowerUp(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height, imagePath,0.4f, 90);
        loadImage();
        this.duration = DEFAULT_DURATION;
    }

    // --- Tạo ra Power Up 30x30 với tham số duration là số frames hiệu lực ---
    public PowerUp(int x, int y, String imagePath, int duration) {
        super(x, y, DEFAULT_WIDTH, DEFAULT_HEIGHT, imagePath, 0.4f, 90);
        loadImage();
        this.duration = Main.DEFAULT_FRAME_MS * duration;
    }

    // --- Power up constructor tự custom duration là số frames hiệu lực---
    public PowerUp(int x, int y, int width, int height, String imagePath, int duration) {
        super(x, y, width, height, imagePath,0.4f, 90);
        loadImage();
        this.duration = Main.DEFAULT_FRAME_MS * duration;
    }

    // --- Áp dụng hiệu ứng vào Ball hoặc Paddle ---
    public abstract void applyEffect(GameObject other);

    // -- Xóa hiệu ứng khỏi Ball hoặc Paddle ---
    public abstract void removeEffect(GameObject other);

    @Override
    public void render (Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(),null);
    }

    @Override
    // --- Kiểm tra va chạm giữa Power Up và Paddle ---
    public boolean checkCollision(GameObject other) {
        //Chỉ kiểm ra va chạm giữa Power Up và Paddle
        //Bỏ qua va chạm với các Object khác
        if (!(other instanceof Paddle)) {
            return false;
        }

        return (getX() < other.getX() + other.getWidth() &&    //cạnh trái của A < cạnh phải của B
                getX() + getWidth() > other.getX() &&          //cạnh phải của A > cạnh trái của B
                getY() < other.getY() + other.getHeight() &&   //cạnh trên của A < cạnh dưới của B
                getY() + getHeight() > other.getY());          //cạnh dưới của A > cạnh trên của B
    }

    // --- Kiểm tra power up có giống nhau không tránh trùng lặp ---
    public boolean checkType(PowerUp other) {
        return this.type == other.type;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public long getDuration() {
        return this.duration;
    }

    //tham số duration là số frame hiệu lực
    public void setDuration(int duration) {
        this.duration = Main.DEFAULT_FRAME_MS * duration;
    }

    public void addDuration() {
        this.duration += Main.DEFAULT_FRAME_MS * 100;
    }

    // --- Quản lý thời gian hiệu lực ---
    public void effectRunningOut() {
        duration -= Main.DEFAULT_FRAME_MS;
    }
}
