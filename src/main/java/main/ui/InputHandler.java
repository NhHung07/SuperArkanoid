package main.java.main.ui;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputHandler implements KeyListener {
    // --- Trạng thái của các phím điều khiển ---
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean spacePressed;
    private boolean escPressed;

    // --- Sử lí sự kiện nhấn phím ---
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        if (key == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
        if (key == KeyEvent.VK_ESCAPE) {
            escPressed = true;
        }
    }

    // --- Sử lí sự kiện nhả phím ---
    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
        if (key == KeyEvent.VK_SPACE) {
            spacePressed = false;
        }
        if (key == KeyEvent.VK_ESCAPE) {
            escPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    // --- Getter ---
    public boolean isLeftPressed() {
        return leftPressed;
    }

    public boolean isRightPressed() {
        return rightPressed;
    }

    public boolean isSpacePressed() {
        return spacePressed;
    }

    public boolean isEscPressed() {
        return escPressed;
    }
}
