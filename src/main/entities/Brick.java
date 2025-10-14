package main.entities;

import java.awt.*;

public class Brick extends GameObject {
    protected int hitPoints;
    protected Color color;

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

    public void deathSound() {
        //tạo tiếng động khi bị phá hủy, sẽ thêm vào khi biết cách chạy nhạc
    }

    // --- Kiểm tra xem gạch đã bị phá hủy hay chưa ---
    public boolean isDestroyed() {
        return hitPoints <= 0;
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

    // --- Render brick ---
    @Override
    public void render(Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
    }
}
