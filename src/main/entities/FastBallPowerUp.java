package main.entities;

import main.core.GameManager;

public class FastBallPowerUp  extends PowerUp {
    public FastBallPowerUp(int x, int y, int width, int height, float duration) {
        super(x, y, width, height, "assets/image/FastBallPowerUp.png", PowerUp.FAST_BALL_POWER_UP, duration);
        loadImage();
    }

    //thêm gia tốc cho quả bóng
    public void applyEffectToBall(Ball ball) {
        ball.setAcceleration(0.1f);
    }

    //đưa bóng về vận tốc ban đầu
    public void removeEffectFromBall(Ball ball) {
        ball.setAcceleration(0);
        ball.setSpeed(GameManager.BALL_INITIAL_SPEED);
    }
}
