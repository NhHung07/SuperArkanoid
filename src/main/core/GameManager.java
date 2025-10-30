package main.core;

import main.entities.*;
import main.ui.*;
import main.utils.*;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameManager {
    // --- Các thành phần chính của game ---
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;
    private SoundManager soundManager = new SoundManager();
    private List<PowerUp> powerUps;

    private boolean spaceReleased = true;

    // --- Trạng thái người chơi ---
    private int score;
    private int lives;

    // --- Trạng thái tổng thể của game ---
    private GameState gameState;

    // --- Bắt đầu game ---
    public void startGame() {
        paddle = new Paddle(350, 550, 100, 25, 1f, "src/resources/images/paddles/paddle.png");
        ball = new Ball(400, 400, 20, 0.4f, "src/resources/images/ball.png");
        bricks = new ArrayList<>();
        powerUps = new ArrayList<>();
        powerUps.add(new ExpandPaddlePowerUp(400, 450, 40, 40));
        score = 0;
        lives = 3;

        // --- Sinh các viên gạch ---
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == 4) {
                    // Hai gạch StrongBrick ở góc
                    bricks.add(new StrongBrick(
                            100 + 63 * j,
                            50 + 53 * i,
                            60,
                            50,
                            "src/resources/images/bricks/strongBrick.png"
                    ));
                } else {
                    // Gạch thường
                    bricks.add(new NormalBrick(
                            100 + 63 * j,
                            50 + 53 * i,
                            60,
                            50,
                            "src/resources/images/bricks/normalBrick.png"
                    ));
                }
            }
        }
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
            Iterator<PowerUp> powerUpIterator = powerUps.iterator();
            while (powerUpIterator.hasNext()) {
                PowerUp powerUp = powerUpIterator.next();
                powerUp.update(Main.DEFAULT_FRAME_MS);

                // Xóa Power Up khi hết hiệu lực hoặc Power Up rơi ra ngoài màn hình
                if (powerUp.getDuration() <= 0 || powerUp.getY() > Main.screenHeight) {
                    powerUpIterator.remove();
                }
            }

            //kiểm tra thời gian hiệu lực của Power Up, hết thì xóa effect
            removeEffect();

            // Kiểm tra các va chạm
            checkCollisions();

            // Cập nhật animation nổ của các viên gạch
            for (Brick brick : bricks.getBricks()) {
                brick.update();
            }

            // --- Kết thúc màn chơi ---
        if (bricks.levelComplete()) {
            bricks.nextLevel();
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
        if (ball.getX() + ball.getWidth() + 10 >= Main.screenWidth) {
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
            if (brick.isDestroyed()) {
                // Khi hiệu ứng nổ đã xong thì mới xóa thật
                if (brick.getExplosion() == null || brick.getExplosion().isFinished()) {
                    bricks.getBricks().remove(i);
                    score += 36;
                }
                continue; // bỏ qua va chạm với bóng
            }
            if (ball.checkCollision(brick)) {
                ball.bounceOff(brick);
                soundManager.playSound("src/resources/sounds/ball-normalBrick.wav", false);
                brick.takeHit();
                if (brick.isDestroyed()) {
                    bricks.remove(i);
                }
                /*if (brick.isDestroyed()) {
                    bricks.getBricks().remove(i);
                    score += 36;
                    if (Math.random() < 0.2) {
                        powerUps.add(new ExpandPaddlePowerUp(
                                brick.getX() + brick.getWidth() / 2 - 15,
                                brick.getY() + brick.getHeight() / 2,
                                30, 30, 5000
                        ));
                    }
                }
                break;*/
            }
        }

        // --- Va chạm giữa Paddle và Power Up
        for (int i = 0; i < powerUps.size(); i++) {
            if (powerUps.get(i).checkCollision(paddle)) {
                //apply effect cho cả ball và paddle
                //nếu là fast ball power up thì đối tượng apply không phải ball thì không có gì xảy ra
                //nếu là expand paddle power up thì đối tượng apply không phải paddle thì không có gì xảy ra
                if (ball.getCurrentPowerUp() == null) {
                    ball.applyPowerUp(powerUps.get(i));
                } else if (!ball.getCurrentPowerUp().checkType(powerUps.get(i))) {
                    ball.applyPowerUp(powerUps.get(i));
                } else {
                    //nếu va chạm với power up cùng loại với power up đang apply effect thì cho duration về max
                    ball.getCurrentPowerUp().setDurationToMax();
                }

                if (paddle.getCurrentPowerUp() == null) {
                    paddle.applyPowerUp(powerUps.get(i));
                } else if (!paddle.getCurrentPowerUp().checkType(powerUps.get(i))) {
                    paddle.applyPowerUp(powerUps.get(i));
                } else {
                    //nếu va chạm với power up cùng loại với power up đang apply effect thì cho duration về max
                    paddle.getCurrentPowerUp().setDurationToMax();
                }

                powerUps.remove(i);
                i--;
            }
        }
    }

    //---Xóa effect và đặt currentPowerUp của ball và paddle về null---
    public void removeEffect() {
        if (ball.getCurrentPowerUp() != null) {
            ball.getCurrentPowerUp().effectRuningOut();

            if (ball.getCurrentPowerUp().getDuration() <= 0) {
                ball.clearPowerUp();
            }
        }

        if (paddle.getCurrentPowerUp() != null) {
            paddle.getCurrentPowerUp().effectRuningOut();

            if (paddle.getCurrentPowerUp().getDuration() <= 0) {
                paddle.clearPowerUp();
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
