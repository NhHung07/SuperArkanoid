package main.core;

import main.ui.*;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    // --- Các thành phần chính của game ---
    private GameManager game;
    private Renderer renderer;
    private InputHandler input;

    private MenuPanel menu;

    // --- Kích thước cửa sổ game ---
    public static final int screenWidth = 816;
    public static final int screenHeight = 639;
    public static final long DEFAULT_FRAME_MS = 16L;

    // --- Constructor ---
    public Main() {
        // --- Thiết lập cơ bản cho cửa sổ ---
        setTitle("Super Arkanoid");
        setSize(screenWidth, screenHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // --- Khởi tạo các thành phần chính ---
        game = new GameManager();
        game.startGame();
        game.setGameState(GameState.MENU);

        setFocusable(true); // Cho phép nhận sự kiện phím
        requestFocusInWindow(); // Đòi quyền nhận phím ngay bây giờ
        renderer = new Renderer(game);
        input = new InputHandler();

        // --- Gắn renderer và input vào JFrame ---
        add(renderer);
        addKeyListener(input);

        // --- Menu và Mouse Listener ---
        menu = new MenuPanel(game);
        renderer.addMouseListener(menu);

        // Hiển thị cửa sổ game
        setVisible(true);

        // --- Vòng lặp game (game loop) sử dụng Timer ---
        Timer timer = new Timer(16, e -> {
            game.updateGame(input);
            renderer.repaint();
        });

        // Bắt đầu vòng lặp
        timer.start();
    }

    // --- Khởi chạy game ---
    public static void main(String[] args) {
        new Main();
    }
}