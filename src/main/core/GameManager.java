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
    private BrickMaker bricks;
    private SoundManager soundManager = new SoundManager();
    private List<PowerUp> powerUps;
    private int currentLevelIndex;

    // --- Biến ngăn giữ phím space để bắn bóng liên tục ---
    private boolean spaceReleased = true;

    // --- Trạng thái người chơi ---
    private int score;
    private int lives;

    // --- Trạng thái tổng thể của game ---
    private GameState gameState;
    private MenuPanel menu;

    // --- Bắt đầu game ---
    public void loadAndStartLevel(int levelIndex) {
        this.currentLevelIndex = levelIndex;

        paddle = new Paddle(350, 550, 100, 25, 1f, "src/resources/images/paddles/paddle.png");

        ball = new Ball(400, 400, 20, 0.4f, "src/resources/images/balls/ballGrey.png");

        powerUps = new ArrayList<>();

        score = 0;
        lives = 3;

        // --- Khởi tạo danh sách gạch ---
        if (this.bricks == null) {
            this.bricks = new BrickMaker();
        }
        this.bricks.makeLevel(levelIndex);
    }

    // --- Tải màn chơi tiếp theo ---
    public void loadNextLevel(int levelIndex) {
        this.currentLevelIndex = levelIndex;

        paddle = new Paddle(350, 550, 100, 25, 1f, "src/resources/images/paddles/paddle.png");

        ball = new Ball(400, 400, 20, 0.4f, "src/resources/images/balls/ballGrey.png");

        powerUps = new ArrayList<>();

        // --- Khởi tạo danh sách gạch ---
        if (this.bricks == null) {
            this.bricks = new BrickMaker();
        }
        this.bricks.makeLevel(levelIndex);

        // Đặt bóng lên paddle
        ball.ballOnPaddle(paddle);
    }

    // --- Cập nhật game sau mỗi khung hình ---
    public void updateGame(InputHandler input) {
        // --- Khi ở menu ---
        if (gameState == GameState.MENU) {
            if (input.isSpacePressed() && spaceReleased) {
                setState(GameState.RUNNING, MenuState.MAIN);
                spaceReleased = false;
            }

            if (!input.isSpacePressed()) {
                spaceReleased = true;
            }

            return;
        }

        // --- Khi đang chơi ---
        if (gameState == GameState.RUNNING) {
            // --- Xử lí pause game ---
            if (input.isEscPressed()) {
                setState(GameState.MENU, MenuState.PAUSE);
            }

            // --- Xử lý di chuyển paddle ---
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

            // Kết thúc màn chơi
            if (bricks.levelComplete()) {
                String nextLevelPath = bricks.readLevel(this.currentLevelIndex + 1);

                if (nextLevelPath == null) {
                    victory();
                } else {
                    loadNextLevel(this.currentLevelIndex + 1);
                    resetBallAndPaddle();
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
                    i--;
                }
                continue; // bỏ qua va chạm với bóng
            }
            if (ball.checkCollision(brick)) {
                ball.bounceOff(brick);
                soundManager.playSound("src/resources/sounds/ball-brick.wav", false);
                brick.takeHit();

                if (brick.isDestroyed()) {
                    // Tọa độ tâm gạch
                    int spawnX = brick.getX() + (brick.getWidth() / 2);
                    int spawnY = brick.getY() + (brick.getHeight() / 2);

                    double chance = Math.random();
                    if (chance < 0.2) {
                        PowerUp newPowerUp = null;
                        if (Math.random() < 0.5) {
                            newPowerUp = new ExpandPaddlePowerUp(spawnX, spawnY, 60, 15);
                        } else {
                            newPowerUp = new FastBallPowerUp(spawnX, spawnY, 60, 15);
                        }
                        powerUps.add(newPowerUp);
                    }
                }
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
        setState(GameState.MENU, MenuState.GAME_OVER);
        System.out.println("GAME OVER! Final Score: " + score);
    }

    // --- Win game ---
    public void victory() {
        setState(GameState.MENU, MenuState.VICTORY);
        System.out.println("YOU WIN! Final Score: " + score);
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

    public void setMenu(MenuPanel menu) {
        this.menu = menu;
    }

    // --- Xét trạng thái và âm thanh ---
    public void setState(GameState gameState, MenuState menuState) {
        // --- Kiểm tra xem có trùng trạng thái với lúc trước không ---
        if ((gameState == GameState.RUNNING && this.gameState == gameState)
                || (gameState == GameState.MENU && this.gameState == gameState && menuState == this.menu.getMenuState())) {
            return;
        }

        // --- Xét trạng thái ---
        this.gameState = gameState;
        this.menu.setMenuState(menuState);

        // --- Dừng âm thanh để phát âm thanh mới ---
        soundManager.stopAll();

        // --- Chọn âm thanh phát ---
        if (gameState == GameState.RUNNING) {
            soundManager.playSound("src/resources/sounds/background.wav", true);
        } else if (gameState == GameState.MENU) {
            if (menu.getMenuState() == MenuState.GAME_OVER) {
                soundManager.playSound("src/resources/sounds/gameOver.wav", false);
            } else  if (menu.getMenuState() == MenuState.VICTORY) {
                soundManager.playSound("src/resources/sounds/victory.wav", false);
            } else if (menu.getMenuState() == MenuState.SETTINGS
                    || menu.getMenuState() == MenuState.MAIN
                    || menu.getMenuState() == MenuState.HOW_TO_PLAY
                    ||  menu.getMenuState() == MenuState.LEVEL_SELECT) {
                soundManager.playSound("src/resources/sounds/menu.wav", true);
            }
        }
    }

    public SoundManager getSoundManager() {
        return soundManager;
    }
}
