package main.entities;

import main.core.GameManager;

import javax.imageio.ImageIO;
import java.awt.image.*;
import java.io.File;
import java.io.IOException;

public class FastBallPowerUp  extends PowerUp {
    private float ballInitialSpeed;

    private static BufferedImage fastBall;

    // --- Constructor ---
    public FastBallPowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/resources/images/powerUp/FastBallPowerUp.png");
        this.setType(PowerUp.FastBall);
        loadFastBallImage();
    }

    public FastBallPowerUp(int x, int y, int width, int height, long duration) {
        super(x, y, width, height, "src/resources/images/powerUp/FastBallPowerUp.png", duration);
        this.setType(PowerUp.FastBall);
        loadFastBallImage();
    }

    // --- Load ảnh fast ball ---
    private void loadFastBallImage() {
        if (fastBall == null) {
            try {
                fastBall = ImageIO.read(new File("src/resources/images/balls/fastBall.png"));
            } catch (IOException e) {}
        }
    }

    // --- Thêm gia tốc cho quả bóng ---
    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ballInitialSpeed = ball.getSpeed();

        ball.setAcceleration(0.0005f);

        ball.setPowerUpImage(fastBall);
    }

    // --- Đưa bóng về vận tốc ban đầu ---
    @Override
    public void removeEffect(GameObject other) {
        if(!(other instanceof Ball)) {
            return;
        }

        Ball ball = (Ball) other;

        ball.setAcceleration(0);
        ball.setSpeed(ballInitialSpeed);

        ball.resetOriginalImage();
    }
}
