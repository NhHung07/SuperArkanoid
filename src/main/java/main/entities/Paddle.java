package main.java.main.entities;

import main.java.main.core.Main;
import main.java.main.entities.PowerUp.PaddlePowerUp.ExpandPaddlePowerUp;
import main.java.main.entities.PowerUp.PaddlePowerUp.PaddlePowerUp;
import main.java.main.entities.PowerUp.PowerUp;

import java.awt.*;
import java.util.ArrayList;

public class Paddle extends MovableObject {
    //PowerUp hiện tại mà Paddle đang có
    private ArrayList<PowerUp> currentPowerUps = new ArrayList<>();;

    // --- Constructor ---
    public Paddle(int x, int y, int width, int height, float speed, String imagePath) {
        super(x, y, width, height, speed, imagePath);
//        this.currentPowerUp = null;
    }

    public Paddle(int x, int y, int width, int height, float speed) { super(x, y, width, height, speed); }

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
        if (!(powerUp instanceof PaddlePowerUp)) {
            return;
        }

        currentPowerUps.add(powerUp);
        powerUp.applyEffect(this);
    }

    // --- Xóa PowerUp hiện tại ---
    public void clearPowerUp() {
        for (int i = 0; i < currentPowerUps.size(); i++) {
            if (currentPowerUps.get(i).getDuration() <= 0) {
                currentPowerUps.get(i).removeEffect(this);
                currentPowerUps.remove(i);
                i--;
            } else {
                currentPowerUps.get(i).effectRunningOut();
            }
        }
    }

    public boolean havePowerUp(PowerUp other) {
        for (int i = 0; i < currentPowerUps.size(); i++) {
            if (currentPowerUps.get(i).checkType(other)) {
                currentPowerUps.get(i).addDuration();
                return true;
            }
        }

        return false;
    }

    // --- Render paddle ---
    @Override
    public void render(Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
    }

    public ArrayList<PowerUp> getCurrentPowerUps() {
        return currentPowerUps;
    }
}
