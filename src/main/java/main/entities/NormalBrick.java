package main.java.main.entities;

import java.awt.Color;

public class NormalBrick extends Brick {
    public NormalBrick(int x, int y, int width, int height) {
        super(x, y, width, height, 1, "src/main/resources/images/bricks/normalBrick.png");
    }

    @Override
    public boolean checkCoordinate(int x, int y) {
        return Double.compare(x, this.getX()) == 0
            && Double.compare(y, this.getY()) == 0;  
    }
}
