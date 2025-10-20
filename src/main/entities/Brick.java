package main.entities;

import java.awt.*;

import main.utils.SoundManager;

public class Brick extends GameObject {
    protected int hitPoints;
    protected Color color;
    protected SoundManager sound = new SoundManager();

    // --- Constructor ---
    public Brick(int x, int y, int width, int height,  int hitPoints, String imagePath) {
        super(x, y, width, height, imagePath);
        this.hitPoints = hitPoints;
    }

    // --- Giảm số hitPoints khi bị bóng va chạm ---
    public void takeHit() {
        if (hitPoints > 0) {
            hitPoints--;
        }
    }

    //tạo tiếng động khi bị phá hủy
    public void deathSound() {
        this.sound.playSound("src/resources/sounds/ball-normalBrick.wav", false);
    }

    // --- Kiểm tra xem gạch đã bị phá hủy hay chưa ---
    public boolean isDestroyed() {
        if (hitPoints <= 0) {
            this.deathSound();
            return true;
        }
        return false;
    }

    // --- Getter & Setter ---
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public SoundManager getSoundManager() {
        return sound;
    }

    // --- Render brick ---
    @Override
    public void render(Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
    }
}
