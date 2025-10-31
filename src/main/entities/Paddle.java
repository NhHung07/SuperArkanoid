package main.entities;

import main.core.Main;
import main.entities.PowerUp.PaddlePowerUp.ExpandPaddlePowerUp;
import main.entities.PowerUp.PowerUp;

import java.awt.*;

public class Paddle extends MovableObject {
    //PowerUp hiện tại mà Paddle đang có
    private PowerUp currentPowerUp;

    // --- Constructor ---
    public Paddle(int x, int y, int width, int height, float speed, String imagePath) {
        super(x, y, width, height, speed, imagePath);
        this.currentPowerUp = null;
    }

    // --- Di chuyển Paddle sang trái ---
    public void moveLeft() {
        setMoveAngle(180);
        setAcceleration(0);
        move(Main.DEFAULT_FRAME_MS);
        if (getX() < 0) {
            setX(0);
        }
    }

    // --- Di chuyển Paddle sang phải ---
    public void moveRight() {
        setMoveAngle(0);
        setAcceleration(0);
        move(Main.DEFAULT_FRAME_MS);
        if (getX() + getWidth() > Main.screenWidth) {
            setX(Main.screenWidth - getWidth());
        }
    }

    // --- Áp dụng hiệu ứng PowerUp cho Paddle ---
    public void applyPowerUp(PowerUp powerUp) {
        if (!(powerUp instanceof ExpandPaddlePowerUp)) {
            return;
        }

        this.currentPowerUp = powerUp;
        currentPowerUp.applyEffect(this);
    }

    // --- Xóa PowerUp hiện tại ---
    public void clearPowerUp() {
        currentPowerUp.removeEffect(this);
        this.currentPowerUp = null;
    }

    // --- Render paddle ---
    @Override
    public void render(Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
    }

    public PowerUp getCurrentPowerUp() {
        return currentPowerUp;
    }
}
