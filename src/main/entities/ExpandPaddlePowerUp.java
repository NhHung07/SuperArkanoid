package main.entities;

public class ExpandPaddlePowerUp extends PowerUp {
    public ExpandPaddlePowerUp(int x, int y, int width, int height) {
        super(x, y, width, height, "src/resources/images/powerUp/ExpandPaddlePowerUp.png");
        this.loadImage();
        this.setType(PowerUp.ExpandPaddle);
    }

    public ExpandPaddlePowerUp(int x, int y, int width, int height, long duration) {
        super(x, y, width, height, "src/resources/images/powerUp/ExpandPaddlePowerUp.png", duration);
        this.loadImage();
        this.setType(PowerUp.ExpandPaddle);
    }

    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Paddle)) {
            return;
        }

        Paddle paddle = (Paddle) other;

        //để tránh trán viền khi tăng kích cỡ thì phải lùi tọa độ về 1 đoạn bằng đoạn tăng lên của kích cỡ
        paddle.setX(paddle.getX() - paddle.getWidth());
        paddle.setY(paddle.getY() - paddle.getHeight());

        //tăng kích cỡ lên 2 lần
        paddle.setWidth(paddle.getWidth() * 2);
        paddle.setHeight(paddle.getHeight() * 2);
    }

    @Override
    public void removeEffect(GameObject other) {
        if (!(other instanceof Paddle)) {
            return;
        }

        Paddle paddle = (Paddle) other;

        //trả về tọa độ chuẩn
        paddle.setX(paddle.getX() + paddle.getWidth());
        paddle.setY(paddle.getY() + paddle.getHeight());

        //trả về kích cỡ ban đầu
        paddle.setWidth(paddle.getWidth() / 2);
        paddle.setHeight(paddle.getHeight() / 2);
    }
}
