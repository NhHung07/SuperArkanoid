package main.java.main.core;

import main.java.main.ui.*;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    // --- Các thành phần chính của game ---
    private GameManager game;
    private Renderer renderer;
    private InputHandler input;

    private MenuPanel menu;

    // --- Kích thước cửa sổ game ---
    public static final int screenWidth = 810;
    public static final int screenHeight = 635;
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
        input = new InputHandler();

        menu = new MenuPanel(game);
        game.setMenu(menu);

        renderer = new Renderer(game, menu);

        game.setState(GameState.MENU,  MenuState.MAIN);

        renderer.addMouseListener(menu);
        renderer.addMouseMotionListener(menu);
        addKeyListener(input);

        // --- Gắn renderer và input vào JFrame ---
        add(renderer);
        setFocusable(true); // Cho phép nhận sự kiện phím
        requestFocusInWindow(); // Đòi quyền nhận phím ngay bây giờ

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