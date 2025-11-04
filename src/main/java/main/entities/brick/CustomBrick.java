package main.entities.brick;

import java.awt.*;

import main.utils.BrickMaker;
import main.utils.SoundManager;
import main.entities.Explosion;

public class CustomBrick extends Brick {
    // --- Constructor ---
    public CustomBrick(int x, int y, int width, int height,  int hitPoints, String imagePath) {
        super(x, y, width, height, hitPoints, imagePath);
    }

    // --- Giảm số hitPoints khi bị bóng va chạm ---
    public void takeHit() {
        super.takeHit();
        if (!this.isDestroyed()) {
            // Nếu gạch chưa bị phá hủy (chỉ mất máu), thì cập nhật ảnh
            this.loadImage(updateImageByHitPoints(this.hitPoints));
        }
    }

    //tạo tiếng động khi bị phá hủy
    public void deathSound() {
        this.sound.playSound("src/main/resources/sounds/destroyBrick.wav", false);
    }

    // --- Kiểm tra xem gạch đã bị phá hủy hay chưa ---
    public boolean isDestroyed() {
        if (hitPoints <= 0) {
            //this.deathSound();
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

    // --- Đổi màu theo máu ---
    public static String updateImageByHitPoints(int hitPoints) {
        switch (hitPoints) {
            case 2: return "src/main/resources/images/bricks/2.png";
            case 3: return "src/main/resources/images/bricks/3.png";
            case 4: return "src/main/resources/images/bricks/4.png";
            case 5: return "src/main/resources/images/bricks/5.png";
            default: return "src/main/resources/images/bricks/normalBrick.png";
        }
    }
}