import java.util.ArrayList;
import java.util.List;

public class GameManager {
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;
    private List<PowerUp> powerUps;
    private int score;
    private int lives;
    private GameState gameState;

    public void startGame() {
        paddle = new Paddle(350, 550, 100, 25);
        ball = new Ball(400, 400, 20, 20);
        bricks = new ArrayList<Brick>();
        powerUps = new ArrayList<PowerUp>();

        score = 0;
        lives = 5;
        gameState = GameState.MENU;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                bricks.add(new NormalBrick(100 + 63 * j, 50 + 53 * i, 60, 50));
            }
        }
    }

    public void updateGame(InputHandler input) {
        if (gameState == GameState.MENU) {
            if (input.isSpacePressed()) {
                setGameState(GameState.RUNNING);
            }
            return;
        }

        if (gameState == GameState.GAME_OVER) {
            if (input.isSpacePressed()) {
                startGame();
                setGameState(GameState.RUNNING);
            }
            return;
        }

        if (gameState == GameState.RUNNING) {
            if (input.isLeftPressed()) {
                paddle.moveLeft();
            }
            if (input.isRightPressed()) {
                paddle.moveRight();
            }

            ball.update();
            checkCollisions();

            if (lives <= 0) {
                gameOver();
            }
        }
    }

    public void checkCollisions() {
        if (ball.checkCollision(paddle)) {
            ball.bounceOff(paddle);
        }

        if (ball.getX() <= 0) {
            ball.bounceX();
        }
        if (ball.getX() + ball.getWidth() >= Main.screenWidth) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        if (ball.getY() + ball.getHeight() >= Main.screenHeight) {
            lives--;
            if (lives > 0) {
                resetBallAndPaddle();
            }
        }

        for (int i = 0; i < bricks.size(); i++) {
            Brick brick = bricks.get(i);
            if (ball.checkCollision(brick)) {
                ball.bounceOff(brick);
                brick.takeHit();
                if (brick.isDestroyed()) {
                    bricks.remove(i);
                    score += 36;
                }
                break;
            }
        }
    }

    public void resetBallAndPaddle() {
        paddle.setX(400);
        paddle.setY(550);
        ball.setX(400);
        ball.setY(400);
    }

    public void gameOver() {
        gameState = GameState.GAME_OVER;
        System.out.println("GAME OVER! Final Score: " + score);
    }

    public Paddle getPaddle() {
        return paddle;
    }

    public Ball getBall() {
        return ball;
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public List<PowerUp> getPowerUps() {
        return powerUps;
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }
}
