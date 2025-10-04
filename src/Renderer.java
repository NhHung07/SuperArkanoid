import javax.swing.*;
import java.awt.*;

public class Renderer extends JPanel {
    private GameManager game;

    public Renderer(GameManager game) {
        this.game = game;
        setFocusable(true);
        setBackground(Color.BLACK);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        if (game.getGameState() == GameState.MENU) {
            g2d.setColor(Color.YELLOW);
            g2d.drawString("Press SPACE to Start", 360, 300);
            return;
        }

        if (game.getGameState() == GameState.GAME_OVER) {
            g2d.setColor(Color.YELLOW);
            g2d.drawString("GAME OVER" + game.getScore(), 360, 300);
            return;
        }

        Paddle paddle = game.getPaddle();
        g2d.setColor(Color.RED);
        g2d.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());

        Ball ball = game.getBall();
        g2d.setColor(Color.GREEN);
        g2d.fillOval(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight());

        for (Brick brick : game.getBricks()) {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
        }

        g2d.setColor(Color.YELLOW);
        g2d.drawString("Score: " + game.getScore(), 10, 20);
        g2d.drawString("Lives: " + game.getLives(), 500, 20);
    }
}
