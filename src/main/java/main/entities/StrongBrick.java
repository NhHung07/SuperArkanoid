package main.java.main.entities;

import java.awt.*;

public class StrongBrick extends Brick {
    // --- Constructor ---
    public StrongBrick(int x, int y, int width, int height) {
        super(x, y, width, height, -1,"src/main/resources/images/bricks/strongBrick.png");
    }


    @Override
    public void takeHit() {}

    @Override
    // --- Gạch không thể phá hủy ---
    public boolean isDestroyed() {
        return false;
    }
}
