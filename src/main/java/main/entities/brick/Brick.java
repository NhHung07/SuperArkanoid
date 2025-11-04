package main.entities.brick;

import java.awt.*;

import main.entities.GameObject;
import main.utils.BrickMaker;
import main.utils.SoundManager;
import main.entities.Explosion;

public abstract class Brick extends GameObject {
    protected int hitPoints;
    protected SoundManager sound = new SoundManager();
    protected Explosion explosion;


    // --- Constructor ---
    public Brick(int x, int y, int width, int height,  int hitPoints, String imagePath) {
        super(x, y, width, height, imagePath);
        this.hitPoints = hitPoints;
    }

    public Brick(int x, int y, int width, int height, int hitPoints) {
        super(x, y, width, height);
        this.hitPoints = hitPoints;
    }

    // --- Giảm số hitPoints khi bị bóng va chạm ---
    public void takeHit() {
        if (hitPoints > 0) {
            hitPoints--;
            // Gạch vừa vỡ
            if (isDestroyed()) {
                explode();
            }
        }
    }

    //tạo tiếng động khi bị phá hủy
    public void deathSound() {
        this.sound.playSound("src/main/resources/sounds/destroyBrick.wav", false);
    }

    // --- Kiểm tra xem gạch đã bị phá hủy hay chưa ---
    public boolean isDestroyed() {
        if (hitPoints <= 0) {
            return true;
        }
        return false;
    }

    public void explode() {
        this.deathSound();
        explosion = new Explosion(getX(), getY() - getHeight());
    }

    public void update() {
        if (explosion != null) {
            explosion.update();
        }
    }

    // --- Getter & Setter ---
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public SoundManager getSoundManager() {
        return sound;
    }

    public Explosion getExplosion() {
        return explosion;
    }

    // --- Render brick ---
    @Override
    public void render(Graphics2D g2d) {
        if (!isDestroyed()) {
            g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
        } else if (explosion != null && !explosion.isFinished()) {
            explosion.render(g2d);
        }
    }
}
