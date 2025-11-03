package main.java.main.entities;

public abstract class MovableObject extends GameObject {
    // Thuộc tính vật lý
    protected float dx;
    protected float dy;
    protected float speed;
    protected float acceleration;
    protected float moveAngle; //input in degree

    // --- Constructor ---
    public MovableObject(int x, int y, int width, int height, float speed) {
        super(x, y, width, height);
        this.speed = speed;
    }

    public MovableObject(int x, int y, int width, int height, float speed, float moveAngle) {
        super(x, y, width, height);
        this.speed = speed;
        this.moveAngle = moveAngle;
    }

    public MovableObject(int x, int y, int width, int height, float speed, String imagePath) {
        super(x, y, width, height, imagePath);
        this.speed = speed;
    }

    public MovableObject(int x, int y, int width, int height, String imagePath, float speed, float moveAngle) {
        super(x, y, width, height, imagePath);
        this.speed = speed;
        this.moveAngle = moveAngle;
    }

    // --- Getter & Setter ---
    public float getDx() {
        return dx;
    }

    public void setDx(float dx) {
        this.dx = dx;
    }

    public float getDy() {
        return dy;
    }

    public void setDy(float dy) {
        this.dy = dy;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float getAcceleration() {
        return acceleration;
    }

    public void setAcceleration(float acceleration) {
        this.acceleration = acceleration;
    }

    public float getMoveAngle() {
        return moveAngle;
    }

    public void setMoveAngle(float moveAngle) {
        this.moveAngle = moveAngle;
    }

    // --- Chuẩn hóa góc di chuyển về phạm vi [0, 360) ---
    private void moveAngleNormalization() {
        this.moveAngle %= 360;
        if (moveAngle < 0) {
            moveAngle += 360;
        }
    }

    // --- Chuyển góc từ độ sang radian ---
    private float getMoveAngleToRadians(float moveAngle) {
        return moveAngle * (float) Math.PI / 180.0f;
    }

    // --- Chuyển góc từ radian sang độ ---
    private float getMoveAngleToDegrees(float moveAngle) {
        return moveAngle * 180.0f / (float) Math.PI;
    }

    // --- Cập nhật vị trí của đối tượng dựa trên vận tốc, tốc độ và hướng ---
    // deltaTime Khoảng thời gian giữa hai frame (ms)
    public void move(long deltaTime) {
        // Cập nhật tốc độ theo gia tốc
        this.speed = this.speed + this.acceleration * deltaTime;

        this.moveAngleNormalization();

        // Tính toán thay đổi vị trí theo hướng di chuyển
        this.dx = this.speed * (float)Math.cos(this.getMoveAngleToRadians(moveAngle)) * deltaTime;
        this.dy = this.speed * (float)Math.sin(this.getMoveAngleToRadians(moveAngle)) * deltaTime;

        // Cập nhật vị trí
        addToX((int) dx);
        addToY((int) dy);
    }

    // --- Cập nhật đối tượng ---
    public void update(long deltaTime) {
        move(deltaTime);
    }
}