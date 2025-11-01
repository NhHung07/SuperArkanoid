package main.entities.PowerUp.BallPowerUp;

import main.entities.Ball;
import main.entities.GameObject;
import main.entities.PowerUp.PowerUp;

public class FastBallPowerUp extends BallPowerUp {
    private float ballInitialSpeed;

    // --- Tạo ra Fast Ball Power Up 30x30 với duration 100 frames ---
    public FastBallPowerUp(int x, int y) {
        super(x, y, "src/resources/images/powerUp/FastBallPowerUp.png");
        this.setType(PowerUp.FastBall);
        this.setDuration(100);
    }

    // --- Tạo ra Fast Ball Power Up với duration 100 frams ---
    public FastBallPowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/resources/images/powerUp/FastBallPowerUp.png");
        this.setType(PowerUp.FastBall);
        this.setDuration(100);
    }

    // --- Tạo ra Fast Ball Power Up 30x30 với tham số duration là số frame hiệu lực
    public FastBallPowerUp(int x, int y, int duration) {
        super(x, y, "src/resources/images/powerUp/FastBallPowerUp.png", duration);
        this.setType(PowerUp.FastBall);
    }

    // tham số duration là số frame hiệu lực
    public FastBallPowerUp(int x, int y, int width, int height, int duration) {
        super(x, y, width, height, "src/resources/images/powerUp/FastBallPowerUp.png", duration);
        this.setType(PowerUp.FastBall);
    }

    //thêm gia tốc cho quả bóng
    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ballInitialSpeed = ball.getSpeed();

        ball.setAcceleration(0.0005f);
    }

    //đưa bóng về vận tốc ban đầu
    @Override
    public void removeEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ball.setAcceleration(0);
        ball.setSpeed(ballInitialSpeed);
    }
}
