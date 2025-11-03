package main.java.main.entities;

import main.java.main.core.Main;
import main.java.main.entities.PowerUp.BallPowerUp.BallPowerUp;
import main.java.main.entities.PowerUp.BallPowerUp.MultipleBallPowerUp;
import main.java.main.entities.PowerUp.PowerUp;
import main.java.main.physics.Collision;

import java.awt.*;
import java.util.ArrayList;
import java.awt.image.*;

public class Ball extends MovableObject implements Collision {

    private boolean launched = false; // Kiểm tra bóng được thả chưa
    private ArrayList<PowerUp> currentPowerUps = new ArrayList<>();

    private BufferedImage originalImage;

    // --- Constructor ---
    public Ball(int x, int y, int size, float speed, String imagePath) {
        super(x, y, size, size, speed, imagePath);
    }

    public Ball(int x, int y, int size, float speed) {
        super(x, y, size, size, speed);
    }

    // --- Random góc bật của bóng từ paddle (30 - 150) ---
    public void launch() {
        launched = true;
        //random góc của ball
        float angle = (float) (Math.random() * (-120) - 30);
        setMoveAngle(angle);
        setAcceleration(0);
    }

    // --- Đặt bóng trên paddle ---
    public void ballOnPaddle(Paddle paddle) {
        launched = false;

        setX(paddle.getX() + paddle.getWidth() / 2 - getWidth() / 2);
        setY(paddle.getY() - getHeight() - 1);
    }

    // --- Update vị trí bóng ---
    public void update() {
        if (launched) {
            move(Main.DEFAULT_FRAME_MS);
        }
    }

    // --- Xử lý va chạm giữa bóng và một vật thể ---
    public void bounceOff(GameObject other) {
        // Lấy nửa ngang nửa dọc để tính tâm
        float halfW = this.getWidth() / 2f;
        float halfH = this.getHeight() / 2f;
        float otherHalfW = other.getWidth() / 2f;
        float otherHalfH = other.getHeight() / 2f;

        // Tính tọa độ tâm
        float centerX = this.getX() + halfW;
        float centerY = this.getY() + halfH;
        float otherCenterX = other.getX() + otherHalfW;
        float otherCenterY = other.getY() + otherHalfH;

        // Khoảng cách 2 tâm
        float dx = centerX - otherCenterX;
        float dy = centerY - otherCenterY;

        // Tính độ chồng lấn
        float overlapX = halfW + otherHalfW - Math.abs(dx);
        float overlapY = halfH + otherHalfH - Math.abs(dy);

        // Nếu không chồng lấn => không có va chạm
        if (overlapX <= 0 || overlapY <= 0) return;

        // Va chạm theo trục X, thao tác với overLap để tách vật khỏi vật thể
        if (overlapX < overlapY) {
            if (dx > 0) {   // Ball nằm phía bên phải other
                this.setX((int) (this.getX() + overlapX));
            } else {    // Ball nằm phía bên trái
                this.setX((int) (this.getX() - overlapX));
            }
            bounceX();
        } else {
            if (!(other instanceof Paddle)) {
                if (dy > 0) {   // Ball ở dưới vật thể
                    this.setY((int) (this.getY() + overlapY));
                } else {    // Ball ở trên vật thể
                    this.setY((int) (this.getY() - overlapY));
                }
                bounceY();
            } else {
                this.setY((int) (this.getY() - overlapY));
                float hitPosition = (centerX - otherCenterX) / (other.getWidth() / 2f);
                float angle = hitPosition * 60 - 90;
                setMoveAngle(angle);
            }
        }
    }

    // --- Phản xạ khi chạm vào tường dọc ---
    public void bounceX() {
        if (getMoveAngle() > 180) {
            setMoveAngle(540 - getMoveAngle());
        } else {
            setMoveAngle(180 - getMoveAngle());
        }
    }

    // --- Phản xạ khi chạm vào tường ngang ---
    public void bounceY() {
        setMoveAngle(360 - getMoveAngle());
    }

    // --- Kiểm tra va chạm giữa bóng và một GameObject khác ---
    @Override
    public boolean checkCollision(GameObject other) {
        return (getX() < other.getX() + other.getWidth() &&    //cạnh trái của A < cạnh phải của B
                getX() + getWidth() > other.getX() &&          //cạnh phải của A > cạnh trái của B
                getY() < other.getY() + other.getHeight() &&   //cạnh trên của A < cạnh dưới của B
                getY() + getHeight() > other.getY());          //cạnh dưới của A > cạnh trên của B
    }

    // --- Render bóng ---
    @Override
    public void render(Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), getWidth(), getHeight(), null);
    }

    // --- Lưu ảnh gốc và set ảnh mới ---
    public void setPowerUpImage(BufferedImage newImage) {
        if (this.originalImage == null) {       //  lưu ảnh gốc để sau có thể khôi phục lại
            this.originalImage = this.getImage();
        }
        this.setImage(newImage);
    }

    // --- Đặt lại ảnh gốc ---
    public void resetOriginalImage() {
        if (this.originalImage != null) {
            this.setImage(originalImage);
            this.originalImage = null;
        }
    }
    // --- Getter & Setter ---
    public boolean isLaunched() {
        return launched;
    }

    public void setLaunched(boolean launched) {
        this.launched = launched;
    }

    public int getSize() {
        return this.getHeight();
    }

    public void setSize(int size) {
        this.setWidth(size);
        this.setHeight(size);
    }

    public ArrayList<PowerUp> getCurrentPowerUps() {
        return currentPowerUps;
    }

    // --- Áp dụng hiệu ứng PowerUp cho Ball ---
    public void applyPowerUp(PowerUp powerUp) {
        if (!(powerUp instanceof BallPowerUp)) {
            return;
        }

        currentPowerUps.add(powerUp);
        powerUp.applyEffect(this);
    }

    // --- Xóa PowerUp hiện tại ---
    public void clearPowerUp() {
        for (int i = 0; i < currentPowerUps.size(); i++) {
            if (currentPowerUps.get(i) instanceof MultipleBallPowerUp) {
                if (MultipleBallPowerUp.getClone1() == null && MultipleBallPowerUp.getClone2() == null) {
                    currentPowerUps.remove(i);
                    i--;
                }
            } else {
                if (currentPowerUps.get(i).getDuration() <= 0) {
                    currentPowerUps.get(i).removeEffect(this);
                    currentPowerUps.remove(i);
                    i--;
                } else {
                    currentPowerUps.get(i).effectRunningOut();
                }
            }
        }
    }

    // --- Kiểm tra xem Ball đã có Power Up other chưa ---
    public boolean havePowerUp(PowerUp other) {
        for (PowerUp powerUp : currentPowerUps) {
            if (powerUp.checkType(other)) {
                //nếu có thì chỉnh duration về max
                powerUp.addDuration();
                return true;
            }
        }
        return false;
    }
}
