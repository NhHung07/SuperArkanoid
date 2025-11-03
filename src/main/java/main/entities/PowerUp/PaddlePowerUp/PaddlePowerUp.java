package main.java.main.entities.PowerUp.PaddlePowerUp;

import main.java.main.entities.GameObject;
import main.java.main.entities.Paddle;
import main.java.main.entities.PowerUp.PowerUp;

public abstract class PaddlePowerUp extends PowerUp {

    // --- Tạo ra Paddle Power Up 30x30 với duration mặc định
    public PaddlePowerUp(int x, int y, String imagePath) {
        super(x, y, imagePath);
    }

    public PaddlePowerUp(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height, imagePath);
    }

    public PaddlePowerUp(int x, int y, int width, int height, String imagePath, int duration) {
        super(x, y, width, height, imagePath, duration);
    }

    public abstract void applyEffect(GameObject other);

    public abstract void removeEffect(GameObject other);
}
