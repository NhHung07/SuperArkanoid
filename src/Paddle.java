import java.awt.*;

public class Paddle extends MovableObject {
    private PowerUp currentPowerUp;

    public Paddle(int x, int y, int width, int height, float speed) {
        super(x, y, width, height);
        this.speed = speed;
        this.currentPowerUp = null;
    }

    public void moveLeft(long deltaTime) {
        setMoveAngle(180);
        setAcceleration(0);
        move(deltaTime);
    }

    public void moveRight(long deltaTime) {
        setMoveAngle(0);
        setAcceleration(0);
        move(deltaTime);
    }

    public void applyPowerUp(PowerUp powerUp) {
        this.currentPowerUp = powerUp;
        // Xử lý va chạm và apply powerUp
    }

    public void clearPowerUp() {
        this.currentPowerUp = null;
    }

    public void render(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(getX(), getY(), getWidth(), getHeight());
    }

}
