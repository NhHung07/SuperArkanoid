package main.java.main.entities.PowerUp.BallPowerUp;

import main.java.main.core.Main;
import main.java.main.entities.Ball;
import main.java.main.entities.GameObject;

public class BigBallPowerUp extends BallPowerUp {
    private int ball_initial_size;
    private int size_increase = 10;

    public BigBallPowerUp(int x, int y) {
        super(x, y, "src/main/resources/images/powerUp/BigBallPowerUp.png");
        this.setType(BigBall);
    }

    public BigBallPowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/main/resources/images/powerUp/BigBallPowerUp.png");
        this.setType(BigBall);
    }

    public BigBallPowerUp(int x, int y, int width, int height, int duration) {
        super(x, y, width, height, "src/main/resources/images/powerUp/BigBallPowerUp.png", duration);
        this.setType(BigBall);
    }

    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ball_initial_size = ball.getSize();

        //lùi tọa độ bóng nếu bóng tràn viền
        if (ball.getX() + size_increase > Main.screenWidth) {
            ball.setX(ball.getX() - size_increase);
        }
        if (ball.getY() + size_increase > Main.screenHeight) {
            ball.setY(ball.getY() - size_increase);
        }

        ball.setSize(ball.getSize() + size_increase);
    }

    @Override
    public void removeEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ball.setSize(ball_initial_size);
    }
}
