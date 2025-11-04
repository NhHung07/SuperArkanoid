package main.core;

import main.entities.*;
import main.entities.PowerUp.BallPowerUp.MultipleBallPowerUp;
import main.entities.PowerUp.PowerUp;
import main.ui.*;
import main.utils.FontManager;
import main.entities.brick.Brick;
import main.entities.brick.BoomBrick;
import main.entities.brick.CustomBrick;
import main.entities.brick.NormalBrick;
import main.entities.brick.PowerUpBrick;
import main.entities.brick.StrongBrick;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Renderer extends JPanel {
    private GameManager game;
    private MenuPanel menu;
    private BufferedImage playImg;
    private BufferedImage overImg;
    private BufferedImage heartImg;

    // --- Khởi tạo Renderer và cấu hình giao diện vẽ ---
    public Renderer(GameManager game, MenuPanel menu) {
        this.game = game;
        this.menu = menu;
        setFocusable(true);
        try {
            playImg = ImageIO.read(new File("src/main/resources/images/ui/play.png"));
            heartImg = ImageIO.read(new File("src/main/resources/images/ui/heartImg.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- Phương thức vẽ lại toàn bộ khung hình ---
    @Override
    public void paintComponent(Graphics g) {
        // Xóa khung hình cũ trước khi vẽ mới
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // --- Giao diện Menu(có các sub menu, gameOver, victory) ---
        if (game.getGameState() == GameState.MENU) {
            menu.render(g2d);
            if (menu.getMenuState() == MenuState.GAME_OVER || menu.getMenuState() == MenuState.VICTORY) {
                g2d.setColor(Color.YELLOW);
                g2d.setFont(FontManager.getCustomerFont(48f));
                g2d.drawString("SCORE: " + game.getScore(), 225, 300);
            }
            return;
        }

        g2d.drawImage(playImg, 0, 0, 800, 600, null);

        // --- Vẽ Paddle ---
        Paddle paddle = game.getPaddle();
        paddle.render(g2d);

        // --- Vẽ Bóng ---
        Ball ball = game.getBall();
        ball.render(g2d);

        // --- Vẽ Các Viên Gạch ---
        for (Brick brick : game.getBricks()) {
            brick.render(g2d);
        }

        // --- Hiển thị Thông tin ---
        g2d.setColor(Color.YELLOW);
        g2d.setFont(FontManager.getCustomerFont(20f));
        g2d.drawString("Score: " + game.getScore(), 10, 20);

        // --- Vẽ mạng bằng hình trái tim (góc phải trên) ---
        int lives = game.getLives();
        int heartSize = 50; // kích thước trái tim
        int distance = 50;    // khoảng cách giữa các trái tim
        int startX = 800 - heartSize - 10; // vị trí trái tim đầu tiên (mép phải - 10px)
        int startY = 5;                     // cách mép trên 5px

        for (int i = 0; i < lives; i++) {
            // vẽ từ phải sang trái
            int x = startX - i * distance;
            g2d.drawImage(heartImg, x, startY, heartSize, heartSize, null);
        }

        // --- Vẽ các Power Up ---
        for (PowerUp powerUp : game.getPowerUps()) {
            powerUp.render(g2d);
        }

        // --- Vẽ các bóng clone từ multiple ball power up ---
        if (MultipleBallPowerUp.getClone1() != null) {
            MultipleBallPowerUp.getClone1().render(g2d);
        }
        if (MultipleBallPowerUp.getClone2() != null) {
            MultipleBallPowerUp.getClone2().render(g2d);
        }
    }
}
