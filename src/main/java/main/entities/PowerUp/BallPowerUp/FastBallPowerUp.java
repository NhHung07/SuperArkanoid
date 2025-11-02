package main.java.main.entities.PowerUp.BallPowerUp;

import main.java.main.entities.Ball;
import main.java.main.entities.GameObject;
import main.java.main.entities.PowerUp.PowerUp;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class FastBallPowerUp extends BallPowerUp {
    private float ballInitialSpeed;

    private static BufferedImage fastBall;

    // --- Tạo ra Fast Ball Power Up 30x30 với duration 100 frames ---
    public FastBallPowerUp(int x, int y) {
        super(x, y, "src/main/resources/images/powerUp/FastBallPowerUp.png");
        this.setType(PowerUp.FastBall);
        this.setDuration(100);
        loadFastBallImage();
    }

    // --- Tạo ra Fast Ball Power Up với duration 100 frams ---
    public FastBallPowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/main/resources/images/powerUp/FastBallPowerUp.png");
        this.setType(PowerUp.FastBall);
        this.setDuration(100);
        loadFastBallImage();
    }

    // --- Tạo ra Fast Ball Power Up 30x30 với tham số duration là số frame hiệu lực
    public FastBallPowerUp(int x, int y, int duration) {
        super(x, y, "src/main/resources/images/powerUp/FastBallPowerUp.png", duration);
        this.setType(PowerUp.FastBall);
        loadFastBallImage();
    }

    // tham số duration là số frame hiệu lực
    public FastBallPowerUp(int x, int y, int width, int height, int duration) {
        super(x, y, width, height, "src/main/resources/images/powerUp/FastBallPowerUp.png", duration);
        this.setType(PowerUp.FastBall);
        loadFastBallImage();
    }

    // --- Load ảnh fast ball ---
    private void loadFastBallImage() {
        if (fastBall == null) {
            try {
                fastBall = ImageIO.read(new File("src/main/resources/images/balls/fastBall.png"));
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
