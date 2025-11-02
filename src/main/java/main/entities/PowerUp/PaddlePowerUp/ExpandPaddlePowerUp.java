package main.java.main.entities.PowerUp.PaddlePowerUp;

import main.java.main.entities.GameObject;
import main.java.main.entities.Paddle;
import main.java.main.entities.PowerUp.PowerUp;

public class ExpandPaddlePowerUp extends PaddlePowerUp {
    public ExpandPaddlePowerUp(int x, int y) {
        super(x, y, "src/main/resources/images/powerUp/ExpandPaddlePowerUp.png");
    }

    public ExpandPaddlePowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/main/resources/images/powerUp/ExpandPaddlePowerUp.png");
        this.setType(PowerUp.ExpandPaddle);
    }

    public ExpandPaddlePowerUp(int x, int y, int width, int height, int duration) {
        super(x, y, width, height, "src/main/resources/images/powerUp/ExpandPaddlePowerUp.png", duration);
        this.setType(PowerUp.ExpandPaddle);
    }

    // --- Tăng kích thước paddle ---
    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Paddle)) {
            return;
        }

        Paddle paddle = (Paddle) other;

        //để tránh trán viền khi tăng kích cỡ thì phải lùi tọa độ về 1 đoạn bằng đoạn tăng lên của kích cỡ
        if (paddle.getX() - paddle.getWidth() >= 0) {
            paddle.setX(paddle.getX() - paddle.getWidth());
        }

        //tăng kích cỡ lên 2 lần
        paddle.setWidth(paddle.getWidth() * 2);
    }

    // --- Trả lại paddle ban đầu ---
    @Override
    public void removeEffect(GameObject other) {
        if (!(other instanceof Paddle)) {
            return;
        }

        Paddle paddle = (Paddle) other;

        //trả về kích cỡ ban đầu
        paddle.setWidth(paddle.getWidth() / 2);
    }
}
