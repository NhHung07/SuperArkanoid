package main.java.main.entities.PowerUp.BallPowerUp;

import main.java.main.entities.Ball;
import main.java.main.entities.GameObject;

public class MultipleBallPowerUp extends BallPowerUp{
    private static Ball clone1;
    private static Ball clone2;

    private String cloneImagePath = "src/main/resources/images/balls/cloneBall.png";

    public MultipleBallPowerUp(int x, int y) {
        super(x, y, "src/main/resources/images/powerUp/MultipleBallPowerUp.png");
        this.setType(MultipleBall);
    }

    @Override
    public void applyEffect(GameObject other) {
        if (!(other instanceof Ball)) {
            return;
        }

        Ball main_ball = (Ball) other;

        clone1 = new Ball(main_ball.getX(), main_ball.getY(), main_ball.getSize(), main_ball.getSpeed(), cloneImagePath);
        clone1.setMoveAngle(((Ball) other).getMoveAngle() + 30);
        clone1.setLaunched(true);

        clone2 = new Ball(main_ball.getX(), main_ball.getY(), main_ball.getSize(), main_ball.getSpeed(), cloneImagePath);
        clone2.setMoveAngle(((Ball) other).getMoveAngle() - 30);
        clone2.setLaunched(true);
    }

    @Override
    public void removeEffect(GameObject other) {
        return;
    }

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

    //this is for testing
}
