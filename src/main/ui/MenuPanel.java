package main.ui;

import main.core.GameManager;
import main.core.GameState;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.File;

// --- Hiển thị và xử lý menu chính của game ---
public class MenuPanel implements MouseListener {
    private GameManager gameManager;
    private BufferedImage background;
    private BufferedImage levelImg, howToPlayImg, settingsImg;
    private MenuState menuState = MenuState.MAIN;

    // --- Các vùng click tương ứng với từng nút ---
    private Rectangle playButton      = new Rectangle(300, 230, 200, 50);
    private Rectangle levelButton     = new Rectangle(300, 290, 200, 50);
    private Rectangle howToPlayButton = new Rectangle(300, 350, 200, 50);
    private Rectangle settingsButton  = new Rectangle(300, 410, 200, 50);
    private Rectangle exitButton      = new Rectangle(300, 470, 200, 50);

    // --- Constructor ---
    public MenuPanel(GameManager gameManager) {
        this.gameManager = gameManager;
        try {
            background = ImageIO.read(new File("src/resources/images/ui/background.png"));
            levelImg = ImageIO.read(new File("src/resources/images/ui/selectLevel.png"));
            howToPlayImg = ImageIO.read(new File("src/resources/images/ui/howToPlay.png"));
            settingsImg = ImageIO.read(new File("src/resources/images/ui/howToPlay.png"));
        } catch (IOException e) {e.printStackTrace();}
    }

    // --- Vẽ các trạng thái của menu ---
    public void render(Graphics2D g2d) {
        if (menuState == MenuState.MAIN) {
            g2d.drawImage(background, 0, 0, 800, 600, null);
        }
        else if (menuState == MenuState.LEVEL_SELECT) {
            g2d.drawImage(levelImg, 0, 0, 800, 600, null);
        }
        else if (menuState == MenuState.SETTINGS) {
            g2d.drawImage(settingsImg, 0, 0, 800, 600, null);
        }
        else  if (menuState == MenuState.HOW_TO_PLAY) {
            g2d.drawImage(howToPlayImg, 0, 0, 800, 600, null);
        }
    }

    // --- Xử lý sự kiện click chuôt ---
    @Override
    public void mouseClicked(MouseEvent e) {
        Point point = e.getPoint();

        // Check click chuột
        if (menuState == MenuState.MAIN) {
            if (playButton.contains(point)) {
                gameManager.setGameState(GameState.RUNNING);
            }
            else if (levelButton.contains(point)) {
                menuState = MenuState.LEVEL_SELECT;
            }
            else if (howToPlayButton.contains(point)) {
                menuState = MenuState.HOW_TO_PLAY;
            }
            else if (settingsButton.contains(point)) {
                menuState = MenuState.SETTINGS;
            }
            else if (exitButton.contains(point)) {
                System.exit(0);
            }
        }
        else {
            // Các nút "Back" trong sub-menu
            if (new Rectangle(300, 430, 200, 100).contains(point)) {
                menuState = MenuState.MAIN;
            }
        }
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
