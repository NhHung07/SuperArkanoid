package main.entities;

import main.core.GameManager;

public class FastBallPowerUp  extends PowerUp {
    private float ballInitialSpeed;

    public FastBallPowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/resources/images/powerUp/FastBallPowerUp.png");
        loadImage();
        this.setType(PowerUp.FastBall);
    }

    public FastBallPowerUp(int x, int y, int width, int height, long duration) {
        super(x, y, width, height, "src/resources/images/powerUp/FastBallPowerUp.png", duration);
        loadImage();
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
        if(!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ball.setAcceleration(0);
        ball.setSpeed(ballInitialSpeed);
    }
}
