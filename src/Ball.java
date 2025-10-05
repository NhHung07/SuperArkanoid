import java.util.List;

public class Ball extends MovableObject {
    private float speed;
    private float directionX = (float) 1.0;
    private float directionY = (float) -1.0;

    public Ball(int x, int y, int size, float speed) {
        super(x, y, size, size);
        this.speed = speed;
    }

    public void update(int screenWidth, int screenHeight, List<GameObject> obstacles) {
        //Update Movement
        move();

        //Check for collisions with screen edges and correct position if necessary
        handleWallCollision(screenWidth, screenHeight);

        if (obstacles != null) {
            for (GameObject obj : obstacles) {
                if (obj == this) continue;
                if (this.checkCollision(obj)) {
                    resolveCollision(obj);
                }
            }
        }


    }

    private void handleWallCollision(int screenWidth, int screenHeight) {
        // Left wall
        if (getX() <= 0) {
            setX() = 0;
            bounceOffVerticalWall();
        }
        // Right wall
        if (getX() + getWidth() >= screenWidth) {
            setX() = screenWidth - getWidth();
            bounceOffVerticalWall();
        }
        // Top wall
        if (getY() <= 0) {
            setY() = 0;
            bounceOffHorizontalWall();
        }
        // Bottom wall
        if (getY() + getHeight() >= screenHeight) {
            // Xử lý Game(Trừ mạng, reset các thứ), Ví dụ
            onBallOutOfBound();
        }
    }

    private void resolveCollision(GameObject other) {
        float halfW = this.getWidth() / 2f;               // Lấy nửa ngang nửa dọc để tính tâm
        float halfH = this.getHeight() / 2f;
        float otherHalfW = other.getWidth() / 2f;
        float otherHalfH = other.getHeight() / 2f;

        float centerX = this.getX() + halfW;               // Tính tọa độ tâm
        float centerY = this.getY() + halfH;
        float otherCenterX = other.getX() + otherHalfW;
        float otherCenterY = other.getY() + otherHalfH;

        float dx = centerX - otherCenterX;                // Khoảng cách 2 tâm
        float dy = centerY - otherCenterY;

        float overlapX = halfW + otherHalfW - Math.abs(dx);     // Tính độ chồng lấn
        float overlapY = halfH + otherHalfH - Math.abs(dy);

        if (overlapX <= 0 || overlapY <= 0) return;

        if (overlapX < overlapY) {                // Va chạm theo trục X, thao tác với overLap để tách vật khỏi vật thể
            if (dx > 0) {                 // Ball nằm phía bên phải other
                this.setX(this.getX() + overlapX);
            } else {                     // Ball nằm phía bên trái
                this.setX(this.getX() - overLapX);
            }
            bounceOffVerticalWall();
        } else {
            if (dy > 0) {
                this.setY(this.getY() + overLapY);
            } else {
                // Ball ở trên other -> dịch lên
                this.setY(this.getY() - overLapY);
            }
            bounceOffHorizontalWall();
        }
    }

    public void bounceOffVerticalWall() {
        directionX = - directionX;
    }

    public void bounceOffHorizontalWall() {
        directionY = - directionY;
    }

    public boolean checkCollision(GameObject other) {
        return (getX() < other.getX() + other.getWidth() &&    //cạnh trái của A < cạnh phải của B
                getX() + getWidth() > other.getX() &&          //cạnh phải của A > cạnh trái của B
                getY() < other.getY() + other.getHeight() &&   //cạnh trên của A < cạnh dưới của B
                getY() + getHeight() > other.getY());          //cạnh dưới của A > cạnh trên của B
    }
}
