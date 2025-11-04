package main;

import main.entities.Ball;
import main.entities.brick.CustomBrick;
import main.entities.Paddle;
import main.entities.GameObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestGame {

    @Test
    public void testBallCollisionDetected() {
        // Ball A
        Ball ball = new Ball(50, 50, 20, 0);
        // Brick B (ở vị trí chồng lên)
        CustomBrick brick = new CustomBrick(60, 60, 30, 30, 2, "src/main/resources/images/bricks/2.png");

        assertTrue(ball.checkCollision(brick));
    }

    @Test
    public void testBallNoCollision() {
        Ball ball = new Ball(0, 0, 20, 0);
        CustomBrick block = new CustomBrick(100, 100, 30, 30, 3,"src/main/resources/images/bricks/3.png");

        assertFalse(ball.checkCollision(block));
    }

    @Test
    public void testBallEdgeTouch() {
        Ball ball = new Ball(0, 0, 20, 0);
        CustomBrick block = new CustomBrick(20, 0, 30, 30, 4, "src/main/resources/images/bricks/4.png"); // chạm cạnh phải
        assertFalse(ball.checkCollision(block)); // tiếp xúc biên, không giao nhau
    }

    @Test
    public void testBallBounceX() {
        Ball ball = new Ball(50, 50, 20, 0);
        ball.setMoveAngle(45);
        ball.bounceX();
        assertEquals(135, ball.getMoveAngle());
    }

    @Test
    public void testBallBounceY() {
        Ball ball = new Ball(50, 50, 20, 0);
        ball.setMoveAngle(135);
        ball.bounceY();
        assertEquals(225, ball.getMoveAngle());
    }

    @Test
    public void testBrickIsDestroyed() {
        CustomBrick brick = new CustomBrick(60, 60, 30, 30, 2, "src/main/resources/images/bricks/2.png");
        brick.takeHit();
        brick.takeHit();

        assertTrue(brick.isDestroyed());
    }

    @Test
    public void testPaddleMoveLeft() {
        Paddle paddle = new Paddle(350, 550, 100, 25, 1f);

        int oldX = paddle.getX();
        paddle.moveLeft();

        assertTrue(paddle.getX() < oldX);

    }
}
