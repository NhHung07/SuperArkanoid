import java.awt.*;

public class Paddle extends MovableObject {
    // PowerUp hiện tại mà Paddle đang có
//    private PowerUp currentPowerUp;

    // --- Constructor ---
    public Paddle(int x, int y, int width, int height, float speed) {
        super(x, y, width, height);
        this.speed = speed;
//        this.currentPowerUp = null;
    }

    // --- Di chuyển Paddle sang trái ---
    public void moveLeft() {
        setMoveAngle(180);
        setAcceleration(0);
        move(Main.DEFAULT_FRAME_MS);
        if (getX() < 0) {
            setX(0);
        }
    }

    // --- Di chuyển Paddle sang phải ---
    public void moveRight() {
        setMoveAngle(0);
        setAcceleration(0);
        move(Main.DEFAULT_FRAME_MS);
        if (getX() + getWidth() > Main.screenWidth) {
            setX(Main.screenWidth - getWidth());
        }
    }

    // --- Áp dụng hiệu ứng PowerUp cho Paddle ---
//    public void applyPowerUp(PowerUp powerUp) {
//        this.currentPowerUp = powerUp;
//        // Xử lý va chạm và apply powerUp
//    }

    // --- Xóa PowerUp hiện tại ---
//    public void clearPowerUp() {
//        this.currentPowerUp = null;
//    }

    // --- Vẽ Paddle lên màn hình ---
    public void render(Graphics2D g2d) {
        g2d.setColor(Color.BLUE);
        g2d.fillRect(getX(), getY(), getWidth(), getHeight());
    }
}
