import javax.swing.*;
import java.awt.*;

public class Renderer extends JPanel {
    private GameManager game;

    // --- Khởi tạo Renderer và cấu hình giao diện vẽ ---
    public Renderer(GameManager game) {
        this.game = game;
        setFocusable(true);
        setBackground(Color.BLACK);
    }

    // --- Phương thức vẽ lại toàn bộ khung hình ---
    @Override
    public void paintComponent(Graphics g) {
        // Xóa khung hình cũ trước khi vẽ mới
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // --- Giao diện Menu ---
        if (game.getGameState() == GameState.MENU) {
            g2d.setColor(Color.YELLOW);
            g2d.drawString("Press SPACE to Start", 360, 300);
            return;
        }

        // --- Giao diện Game Over ---
        if (game.getGameState() == GameState.GAME_OVER) {
            g2d.setColor(Color.YELLOW);
            g2d.drawString("GAME OVER" + game.getScore(), 360, 300);
            return;
        }

        // --- Vẽ Paddle ---
        Paddle paddle = game.getPaddle();
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());

        // --- Vẽ Bóng ---
        Ball ball = game.getBall();
        g2d.setColor(Color.GREEN);
        g2d.fillOval(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight());

        // --- Vẽ Các Viên Gạch ---
        for (Brick brick : game.getBricks()) {
            g2d.setColor(brick.getColor());
            g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
        }

        // --- Hiển thị Thông tin ---
        g2d.setColor(Color.YELLOW);
        g2d.drawString("Score: " + game.getScore(), 10, 20);
        g2d.drawString("Lives: " + game.getLives(), 500, 20);

        // --- Vẽ các Power Up ---
        for (PowerUp powerUp : game.getPowerUps()) {
            powerUp.render(g2d);
        }
    }
}
