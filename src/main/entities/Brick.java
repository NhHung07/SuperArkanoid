package main.entities;

import java.awt.*;

import main.utils.BrickMaker;
import main.utils.SoundManager;
import main.entities.Explosion;

public class Brick extends GameObject {
    protected int hitPoints;
    protected Color color;
    protected SoundManager sound = new SoundManager();
    protected Explosion explosion;
    protected boolean destroyed = false;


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
            if (hitPoints <= 0 && !destroyed) {
                destroyed = true;
                explode();
            } else {
              updateImageByHitPointṣ();
            }
        }
    }

    //tạo tiếng động khi bị phá hủy
    public void deathSound() {
        this.sound.playSound("src/resources/sounds/destroyBrick.wav", false);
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
        System.out.println("am thanh");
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

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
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
        if (!destroyed) {
            g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
        } else if (explosion != null && !explosion.isFinished()) {
            explosion.render(g2d);
        }
    }

    // --- Đổi màu theo máu ---
    public void updateImageByHitPointṣ() {
        if (hitPoints ==1 ) {
            loadImage("src/resources/images/bricks/normalBrick.png");
        } else if (hitPoints ==2) {
            loadImage("src/resources/images/bricks/2.png");
        } else if (hitPoints ==3) {
            loadImage("src/resources/images/bricks/3.png");
        } else if (hitPoints ==4) {
            loadImage("src/resources/images/bricks/4.png");
        } else if (hitPoints ==5) {
            loadImage("src/resources/images/bricks/5.png");
        }
    }
}
