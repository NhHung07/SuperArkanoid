package main.core;

import main.entities.*;
import main.entities.PowerUp.BallPowerUp.BigBallPowerUp;
import main.entities.PowerUp.BallPowerUp.FastBallPowerUp;
import main.entities.PowerUp.BallPowerUp.MultipleBallPowerUp;
import main.entities.PowerUp.PaddlePowerUp.ExpandPaddlePowerUp;
import main.entities.PowerUp.PaddlePowerUp.FastPaddlePowerUp;
import main.entities.PowerUp.PowerUp;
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

        ball = new Ball(400, 400, 20, 0.4f, "src/resources/images/balls/ball.png");

        powerUps = new ArrayList<>();

        score = 0;
        lives = 3;

        // --- Khởi tạo danh sách gạch ---
        if (this.bricks == null) {
            this.bricks = new BrickMaker();
        }
        this.bricks.makeLevel(levelIndex);
    }

    // --- Cập nhật game sau mỗi khung hình ---
    public void updateGame(InputHandler input) {
        // --- Khi ở menu ---
        if (gameState == GameState.MENU) {
            if (input.isSpacePressed() && spaceReleased) {
                loadAndStartLevel(1);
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

            // Cập nhật vị trí bóng clone từ multiple ball power up
            if (MultipleBallPowerUp.getClone1() != null) {
                MultipleBallPowerUp.getClone1().update();
            }

            if (MultipleBallPowerUp.getClone2() != null) {
                MultipleBallPowerUp.getClone2().update();
            }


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
                    loadAndStartLevel(this.currentLevelIndex + 1);
                    resetBallAndPaddle();
                }
            }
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

        if (MultipleBallPowerUp.getClone1() != null) {
            if (MultipleBallPowerUp.getClone1().checkCollision(paddle)) {
                MultipleBallPowerUp.getClone1().bounceOff(paddle);
            }

            if (MultipleBallPowerUp.getClone1().getX() <= 0) {
                MultipleBallPowerUp.getClone1().bounceX();
            }

            if (MultipleBallPowerUp.getClone1().getX() + MultipleBallPowerUp.getClone1().getWidth() + 10 >= Main.screenWidth) {
                MultipleBallPowerUp.getClone1().bounceX();
            }

            if (MultipleBallPowerUp.getClone1().getY() <= 0) {
                MultipleBallPowerUp.getClone1().bounceY();
            }

            if (MultipleBallPowerUp.getClone1().getY() + MultipleBallPowerUp.getClone1().getHeight() >= Main.screenHeight) {
                MultipleBallPowerUp.setClone1(null);
            }
        }

        if (MultipleBallPowerUp.getClone2() != null) {
            if (MultipleBallPowerUp.getClone2().checkCollision(paddle)) {
                MultipleBallPowerUp.getClone2().bounceOff(paddle);
            }

            if (MultipleBallPowerUp.getClone2().getX() <= 0) {
                MultipleBallPowerUp.getClone2().bounceX();
            }

            if (MultipleBallPowerUp.getClone2().getX() + MultipleBallPowerUp.getClone2().getWidth() + 10 >= Main.screenWidth) {
                MultipleBallPowerUp.getClone2().bounceX();
            }

            if (MultipleBallPowerUp.getClone2().getY() <= 0) {
                MultipleBallPowerUp.getClone2().bounceY();
            }

            if (MultipleBallPowerUp.getClone2().getY() + MultipleBallPowerUp.getClone2().getHeight() >= Main.screenHeight) {
                MultipleBallPowerUp.setClone2(null);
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
                        double typeChance = Math.random();
                        if (typeChance < 0.2) {
                            newPowerUp = new ExpandPaddlePowerUp(spawnX, spawnY, 60, 15);
                        } else if (typeChance < 0.4) {
                            newPowerUp = new FastBallPowerUp(spawnX, spawnY, 60, 15);
                        } else if (typeChance < 0.6) {
                            newPowerUp = new FastPaddlePowerUp(spawnX, spawnY, 60, 15);
                        } else if (typeChance < 0.8) {
                            newPowerUp = new BigBallPowerUp(spawnX, spawnY, 60, 15);
                        } else {
                            newPowerUp = new MultipleBallPowerUp(spawnX, spawnY);
                        }
                        powerUps.add(newPowerUp);
                    }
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

            if (MultipleBallPowerUp.getClone1() != null) {
                if (MultipleBallPowerUp.getClone1().checkCollision(brick)) {
                    MultipleBallPowerUp.getClone1().bounceOff(brick);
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
                    break;
                }
            }

            if (MultipleBallPowerUp.getClone2() != null) {
                if (MultipleBallPowerUp.getClone2().checkCollision(brick)) {
                    MultipleBallPowerUp.getClone2().bounceOff(brick);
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
                    break;
                }
            }
        }

        // --- Va chạm giữa Paddle và Power Up
        for (int i = 0; i < powerUps.size(); i++) {
            if (powerUps.get(i).checkCollision(paddle) || powerUps.get(i).getY() > Main.screenHeight) {
                //apply effect cho cả ball và paddle
                //nếu là ball power up thì đối tượng apply không phải ball thì không có gì xảy ra
                //nếu là paddle power up thì đối tượng apply không phải paddle thì không có gì xảy ra
                if (ball.getCurrentPowerUps().isEmpty()) {
                    ball.applyPowerUp(powerUps.get(i));
                } else if (!ball.havePowerUp(powerUps.get(i))) {
                    //ball.havePowerUp() nếu true thì tăng duration đấy luôn
                    ball.applyPowerUp(powerUps.get(i));
                }

                if (paddle.getCurrentPowerUps().isEmpty()) {
                    paddle.applyPowerUp(powerUps.get(i));
                } else if (!paddle.havePowerUp(powerUps.get(i))) {
                    //paddle.havePowerUp() nếu true thì tăng duration power up đấy luôn
                    paddle.applyPowerUp(powerUps.get(i));
                }

                powerUps.remove(i);
                i--;
            }
        }
    }

    //---Xóa effect và đặt currentPowerUp của ball và paddle về null---
    public void removeEffect() {
        ball.clearPowerUp();

        paddle.clearPowerUp();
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

        ball.getCurrentPowerUps().clear();
        MultipleBallPowerUp.setClone1(null);
        MultipleBallPowerUp.setClone2(null);
    }

    // --- Win game ---
    public void victory() {
        setState(GameState.MENU, MenuState.VICTORY);
        System.out.println("YOU WIN! Final Score: " + score);

        ball.getCurrentPowerUps().clear();
        MultipleBallPowerUp.setClone1(null);
        MultipleBallPowerUp.setClone2(null);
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
