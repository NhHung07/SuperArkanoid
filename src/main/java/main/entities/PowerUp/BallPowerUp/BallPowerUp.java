package main.java.main.entities.PowerUp.BallPowerUp;

import main.java.main.entities.Ball;
import main.java.main.entities.GameObject;
import main.java.main.entities.PowerUp.PowerUp;

public abstract class BallPowerUp extends PowerUp {

    // --- Tạo ra Ball Power Up 30x30 với duration mặc định ---
    public BallPowerUp(int x, int y, String imagePath) {
        super(x, y, imagePath);
    }

    // --- Tạo ra Ball Power Up với duration mặc định ---
    public BallPowerUp(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height, imagePath);
    }

    // --- Tạo ra Ball Power Up 30x30 với tham số duration là số frames hiệu lực
    public BallPowerUp(int x, int y, String imagePath, int duration) {
        super(x, y, imagePath, duration);
    }

    // tham số duration là số frames hiệu lực
    public BallPowerUp(int x, int y, int width, int height, String imagePath, int duration) {
        super(x, y, width, height, imagePath, duration);
    }

    // --- Áp dụng hiệu ứng vào Ball---
    public abstract void applyEffect(GameObject other);

    // -- Xóa hiệu ứng khỏi Ball ---
    public abstract void removeEffect(GameObject other);
}
