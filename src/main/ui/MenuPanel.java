package main.ui;

import main.core.GameManager;
import main.core.GameState;
import main.utils.SoundManager;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.File;

// --- Hiển thị và xử lý menu chính của game ---
public class MenuPanel implements MouseListener, MouseMotionListener {
    private GameManager gameManager;
    private BufferedImage background;
    private BufferedImage levelImg, howToPlayImg, settingsImg, pausesImg, gameOverImg, victoryImg;
    private BufferedImage volumeBarImage;
    private BufferedImage volumeKnobImage;
    private MenuState menuState = MenuState.MAIN;

    // --- Các vùng click tương ứng với từng nút ---
    private Rectangle playButton      = new Rectangle(300, 230, 200, 50);
    private Rectangle levelButton     = new Rectangle(300, 290, 200, 50);
    private Rectangle howToPlayButton = new Rectangle(300, 350, 200, 50);
    private Rectangle settingsButton  = new Rectangle(300, 410, 200, 50);
    private Rectangle exitButton      = new Rectangle(300, 470, 200, 50);

    // --- Thanh trượt, núm trượt chỉnh âm thanh ---
    private Rectangle volumeSliderBar = new Rectangle(250, 300, 300, 10);
    private Rectangle volumeSliderKnob = new Rectangle(250, 290, 20, 30);
    private boolean isDraggingVolumeKnob = false;

    // --- Constructor ---
    public MenuPanel(GameManager gameManager) {
        this.gameManager = gameManager;

        try {
            background = ImageIO.read(new File("src/resources/images/ui/background.png"));
            levelImg = ImageIO.read(new File("src/resources/images/ui/selectLevel.png"));
            howToPlayImg = ImageIO.read(new File("src/resources/images/ui/howToPlay.png"));
            settingsImg = ImageIO.read(new File("src/resources/images/ui/setting.png"));
            pausesImg = ImageIO.read(new File("src/resources/images/ui/pauses.png"));
            gameOverImg = ImageIO.read(new File("src/resources/images/ui/gameOver.png"));
            victoryImg = ImageIO.read(new File("src/resources/images/ui/victory.png"));
//            volumeBarImage = ImageIO.read(new File("src/resources/images/ui/volumeBar.png"));
//            volumeKnobImage = ImageIO.read(new File("src/resources/images/ui/volumeKnob.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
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

            // Lấy âm thanh
            SoundManager sm = gameManager.getSoundManager();
            float currentVolume = sm.getVolume();

            // Vẽ thanh trượt
//            g2d.drawImage(volumeBarImage, volumeSliderBar.x, volumeSliderBar.y, volumeSliderBar.width, volumeSliderBar.height, null);
            g2d.setColor(Color.GRAY);
            g2d.fill(volumeSliderBar);

            // Vị trí X nhỏ nhất của núm
            int minX = volumeSliderBar.x;
            // Vị trí X lớn nhất của núm
            int maxX = volumeSliderBar.x + volumeSliderBar.width - volumeSliderKnob.width;
            // Vị trí X hiện tại dựa trên âm lượng
            int knobX = minX + (int)((maxX - minX) * currentVolume);

            // Cập nhật vị trí thanh trượt
            volumeSliderKnob.x = knobX;

            // Vẽ núm trượt
//            g2d.drawImage(volumeKnobImage, volumeSliderKnob.x, volumeSliderKnob.y, volumeSliderKnob.width, volumeSliderKnob.height, null);
            g2d.setColor(Color.CYAN);
            g2d.fill(volumeSliderKnob);
        }
        else  if (menuState == MenuState.HOW_TO_PLAY) {
            g2d.drawImage(howToPlayImg, 0, 0, 800, 600, null);
        }
        else if (menuState == MenuState.PAUSE) {
            g2d.drawImage(pausesImg, 0, 0, 800, 600, null);
        }
        else if (menuState == MenuState.GAME_OVER) {
            g2d.drawImage(gameOverImg, 0, 0, 800, 600, null);
        }
        else if (menuState == MenuState.VICTORY) {
            g2d.drawImage(victoryImg, 0, 0, 800, 600, null);
        }
    }

    // --- Xử lý sự kiện click chuôt ---
    @Override
    public void mouseClicked(MouseEvent e) {
        Point point = e.getPoint();

        // Check click chuột
        if (menuState == MenuState.MAIN) {
            if (playButton.contains(point)) {
                gameManager.loadAndStartLevel(1);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            }
            else if (levelButton.contains(point)) {
                menuState = MenuState.LEVEL_SELECT;
                gameManager.setState(GameState.MENU, MenuState.LEVEL_SELECT);
            }
            else if (howToPlayButton.contains(point)) {
                menuState = MenuState.HOW_TO_PLAY;
                gameManager.setState(GameState.MENU, MenuState.HOW_TO_PLAY);
            }
            else if (settingsButton.contains(point)) {
                menuState = MenuState.SETTINGS;
                gameManager.setState(GameState.MENU, MenuState.SETTINGS);
            }
            else if (exitButton.contains(point)) {
                System.exit(0);
            }
        } else if (menuState == MenuState.PAUSE) {
            if (new Rectangle(300, 320, 200, 50).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(300, 390, 200, 50).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.MENU, MenuState.MAIN);
            }
        } else if (menuState == MenuState.GAME_OVER) {
            if (new Rectangle(300, 340, 200, 50).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.MENU, MenuState.MAIN);
            } else if (new Rectangle(300, 390, 200, 50).contains(point)) {
                System.exit(0);
            }
        } else if (menuState == MenuState.VICTORY) {
            if (new Rectangle(300, 320, 200, 50).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.MENU, MenuState.MAIN);
            } else if (new Rectangle(300, 390, 200, 50).contains(point)) {
                System.exit(0);
            }
        } else if (menuState == MenuState.SETTINGS) {
            if (new Rectangle(300, 400, 200, 50).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.MENU, MenuState.MAIN);
            }

            // Cho phép click trực tiếp lên thanh trượt để nhảy
            if (volumeSliderBar.contains(point)) {
                updateVolumeFromMouse(e.getX());
            }
        } else if (menuState == MenuState.HOW_TO_PLAY) {
            if (new Rectangle(280, 460, 300, 50).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.MENU, MenuState.MAIN);
            }
        } else  if (menuState == MenuState.LEVEL_SELECT) {
            if (new Rectangle(320, 455, 150, 100).contains(point)) {
                menuState = MenuState.MAIN;
                gameManager.setState(GameState.MENU, MenuState.MAIN);
            } else if (new Rectangle(155, 230, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(1);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(255, 230, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(2);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(355, 230, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(3);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(455, 230, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(4);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(555, 230, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(5);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(155, 330, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(6);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(255, 330, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(7);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(355, 330, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(8);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(455, 330, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(9);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            } else if (new Rectangle(555, 330, 90, 90).contains(point)) {
                gameManager.loadAndStartLevel(10);
                gameManager.setState(GameState.RUNNING, MenuState.MAIN);
            }
        }
    }

    // --- Hàm giúp cập nhật âm lượng ---
    private void updateVolumeFromMouse(int mouseX) {
        int minX = volumeSliderBar.x;
        int maxX = volumeSliderBar.x + volumeSliderBar.width;

        // Tính toán âm lượng (từ 0.0f đến 1.0f)
        float newVolume = (float)(mouseX - minX) / (float)volumeSliderBar.width;

        // Giữ giá trị trong khoảng [0.0, 1.0]
        newVolume = Math.max(0.0f, Math.min(1.0f, newVolume));

        // Cập nhật âm lượng trong SoundManager
        gameManager.getSoundManager().setVolume(newVolume);
    }

    // --- Kiểm tra xem có nhấn chuột vào núm không ---
    @Override
    public void mousePressed(MouseEvent e) {
        if (menuState == MenuState.SETTINGS) {
            if (volumeSliderKnob.contains(e.getPoint())) {
                isDraggingVolumeKnob = true; // Bắt đầu kéo
            }
        }
    }

    // --- Dừng kéo ---
    @Override
    public void mouseReleased(MouseEvent e) {
        isDraggingVolumeKnob = false;
    }

    // --- Cập nhật âm lượng nếu đang kéo ---
    @Override
    public void mouseDragged(MouseEvent e) {
        if (isDraggingVolumeKnob) {
            updateVolumeFromMouse(e.getX());
        }
    }

    // --- Getter && Setter---
    public MenuState getMenuState() {
        return menuState;
    }

    public void setMenuState(MenuState menuState) {
        this.menuState = menuState;
    }


    @Override public void mouseMoved(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
