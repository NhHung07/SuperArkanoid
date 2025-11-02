package main.entities.PowerUp.BallPowerUp;

import main.entities.Ball;
import main.entities.GameObject;

public class MultipleBallPowerUp extends BallPowerUp{
    // --- Hai quả bóng phụ được sinh ra khi hiệu ứng được kích hoạt ---
    private static Ball clone1;
    private static Ball clone2;

    // --- Ảnh dùng cho 2 quả bóng phụ ---
    private String cloneImagePath = "src/resources/images/balls/cloneBall.png";

    // --- Constructor ---
    public MultipleBallPowerUp(int x, int y) {
        super(x, y, "src/resources/images/powerUp/MultipleBallPowerUp.png");
        this.setType(MultipleBall);
    }

    // --- Thực thi power up ---
    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball main_ball = (Ball) other;

        // Tạo clone ball 1
        clone1 = new Ball(main_ball.getX(), main_ball.getY(), main_ball.getSize(), main_ball.getSpeed(), cloneImagePath);
        // Cho bóng phụ bay lệch 30 độ sang một bên
        clone1.setMoveAngle(((Ball) other).getMoveAngle() + 30);
        clone1.setLaunched(true);

        // Tạo clone ball 2
        clone2 = new Ball(main_ball.getX(), main_ball.getY(), main_ball.getSize(), main_ball.getSpeed(), cloneImagePath);
        // Cho bóng phụ bay lệch 30 độ sang bên còn lại
        clone2.setMoveAngle(((Ball) other).getMoveAngle() - 30);
        clone2.setLaunched(true);
    }

    // --- Hàm xóa hiệu ứng ---
    @Override
    public void removeEffect(GameObject other) {
        return;
    }

    // --- Getter && Setter ---
    public static Ball getClone1() {
        return clone1;
    }

    public static Ball getClone2() {
        return clone2;
    }

    public static void setClone1(Ball ball) {
        clone1 = ball;
    }

    public static void setClone2(Ball ball) {
        clone2 = ball;
    }
}
