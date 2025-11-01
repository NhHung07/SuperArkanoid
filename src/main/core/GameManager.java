package main.core;

import main.entities.*;
import main.ui.*;
import main.utils.*;


import java.util.ArrayList;
import java.util.List;

public class GameManager {
    // --- Các thành phần chính của game ---
    private Paddle paddle;
    private Ball ball;
    private BrickMaker bricks;
    private SoundManager soundManager = new SoundManager();
    private List<PowerUp> powerUps;

    // --- Các hằng số
    public static final float BALL_INITIAL_SPEED = 0.6f;

    private boolean spaceReleased = true;

    // --- Trạng thái người chơi ---
    private int score;
    private int lives;

    // --- Trạng thái tổng thể của game ---
    private GameState gameState;

    // --- Bắt đầu game ---
    public void startGame() {
        paddle = new Paddle(350, 550, 100, 25, 0.8f, "src/resources/images/paddles/paddle.png");
        ball = new Ball(400, 400, 20, BALL_INITIAL_SPEED, "src/resources/images/ball.png");
        powerUps = new ArrayList<>();
        score = 0;
        lives = 3;

        // --- Sinh các viên gạch ---
        this.bricks = new BrickMaker();
    }

    // --- Cập nhật game sau mỗi khung hình ---
    public void updateGame(InputHandler input) {
        // --- Khi ở menu ---
        if (gameState == GameState.MENU) {
            if (input.isSpacePressed() && spaceReleased) {
                setGameState(GameState.RUNNING);
                spaceReleased = false;
            }

            if (!input.isSpacePressed()) {
                spaceReleased = true;
            }

            return;
        }

        // --- Khi game over ---
        if (gameState == GameState.GAME_OVER) {
            if (input.isSpacePressed() && spaceReleased) {
                startGame();
                setGameState(GameState.MENU);
                spaceReleased = false;
            }

            if (!input.isSpacePressed()) {
                spaceReleased = true;
            }
            return;
        }

        // --- Khi đang chơi ---
        if (gameState == GameState.RUNNING) {
            // Xử lý di chuyển paddle
            if (!input.isSpacePressed()) {
                spaceReleased = true;
            }

            if (input.isLeftPressed()) {
                paddle.moveLeft();
            }
            if (input.isRightPressed()) {
                paddle.moveRight();
            }

            if (!ball.isLaunched()) {
                ball.ballOnPaddle(paddle);
            }

            if (input.isSpacePressed() && !ball.isLaunched() && spaceReleased) {
                ball.launch();
                spaceReleased = false;
            }

            // Cập nhật vị trí bóng
            ball.update();

            // Cập nhật vị trí Power Up
            for (PowerUp powerUp : powerUps) {
                powerUp.update(Main.DEFAULT_FRAME_MS);
            }

            // Kiểm tra các va chạm
            checkCollisions();

            // --- Kết thúc màn chơi ---
        if (bricks.levelComplete()) {
            if (!bricks.nextLevel()) {
                gameOver();
            }
        }

            // Nếu hết mạng → Game Over
            if (lives <= 0) {
                gameOver();
            }
        }
    }

    // --- Kiểm tra va chạm giữa các đối tượng ---
    public void checkCollisions() {
        // --- Va chạm bóng và paddle ---
        if (ball.checkCollision(paddle)) {
            ball.bounceOff(paddle);
        }

        // --- Va chạm tường trái/phải ---
        if (ball.getX() <= 0) {
            ball.bounceX();
        }
        if (ball.getX() + ball.getWidth() * 1.5f >= Main.screenWidth) {
            ball.bounceX();
        }

        // --- Va chạm trần ---
        if (ball.getY() <= 0) {
            ball.bounceY();
        }

        // --- Rơi xuống đáy ---
        if (ball.getY() + ball.getHeight() >= Main.screenHeight) {
            lives--;
            if (lives > 0) {
                resetBallAndPaddle();
            }
        }



        // --- Va chạm bóng và gạch ---
        for (int i = 0; i < bricks.getBricks().size(); i++) {
                Brick brick = bricks.getBricks().get(i);
                if (ball.checkCollision(brick)) {
                    ball.bounceOff(brick);
                    brick.takeHit();
                    if (brick.isDestroyed()) {
                        // Keep a reference to the destroyed brick so we can remove by object
                        Brick destroyed = brick;
                        if (destroyed instanceof BoomBrick) {
                            BoomBrick.exploded(bricks.getBricks(), destroyed.getX(), destroyed.getY());
                        }
                        System.out.println("Second");
                        // Remove the specific brick object rather than by index to avoid
                        // removing the wrong element if exploded() modified the list.
                        bricks.getBricks().remove(destroyed);
                        score += 36;
                    }
                    break;
                }
            }
        }

    // --- Đưa paddle và ball trở lại vị trí ban đầu (sau khi mất mạng) ---
    public void resetBallAndPaddle() {
        paddle.setX(400);
        paddle.setY(550);
        ball.ballOnPaddle(paddle);
    }

    // --- Kết thúc game khi hết mạng ---
    public void gameOver() {
        gameState = GameState.GAME_OVER;
        System.out.println("GAME OVER! Final Score: " + score);
    }

    // --- Các getter & setter ---
    public Paddle getPaddle() {
        return paddle;
    }

    public Ball getBall() {
        return ball;
    }

    public List<Brick> getBricks() {
        return bricks.getBricks();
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
        if (this.gameState == gameState) {
            return;
        }

        this.gameState = gameState;

        soundManager.stopAll();

        if (gameState == GameState.RUNNING) {
            soundManager.playSound("src/resources/sounds/background.wav",true);
        } else if (gameState == GameState.GAME_OVER) {
            soundManager.playSound("src/resources/sounds/gameOver.wav",true);
        } else if (gameState == GameState.MENU) {
            soundManager.playSound("src/resources/sounds/menu.wav",true);
        }
    }

    public SoundManager getSoundManager() {
        return soundManager;
    }
}
