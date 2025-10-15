package main.entities;

import main.utils.SoundManager;

import java.awt.*;

public class StrongBrick extends Brick {
    // --- Constructor ---
    public StrongBrick(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height, -1,imagePath);
    }


    @Override
    public void takeHit() {

    }

    @Override
    // --- Gạch không thể phá hủy ---
    public boolean isDestroyed() {
        return false;
    }
}
