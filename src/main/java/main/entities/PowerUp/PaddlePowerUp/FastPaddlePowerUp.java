package main.java.main.entities.PowerUp.PaddlePowerUp;

import main.java.main.entities.GameObject;
import main.java.main.entities.Paddle;

public class FastPaddlePowerUp extends PaddlePowerUp{
    private float paddle_initial_speed;

    public FastPaddlePowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/main/resources/images/powerUp/FastPaddlePowerUp.png");
        this.setType(FastPaddle);
    }

    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Paddle)) {
            return;
        }

        Paddle paddle = (Paddle) other;

        paddle_initial_speed = paddle.getSpeed();

        paddle.setSpeed(paddle.getSpeed() * 2);
    }

    @Override
    public void removeEffect(GameObject other) {
        if (!(other instanceof Paddle)) {
            return;
        }

        Paddle paddle = (Paddle) other;

        paddle.setSpeed(paddle_initial_speed);
    }
}
