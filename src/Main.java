import javax.swing.*;

public class Main extends JFrame {
    private GameManager game;
    private Renderer renderer;
    private InputHandler input;

    public static final int screenWidth = 640;
    public static final int screenHeight = 480;

    public Main() {
        setTitle("Super Arkanoid");
        setSize(screenWidth, screenHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        game = new GameManager();
        renderer = new Renderer(game);
        input = new InputHandler();

        add(renderer);
        addKeyListener(input);
        setVisible(true);

        Timer timer = new Timer(16, e -> {
           game.updateGame(input);
           renderer.repaint();
        });
        timer.start();
    }

    public static void main(String[] args) {
        new Main();
    }
}
