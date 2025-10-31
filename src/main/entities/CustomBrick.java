package main.entities;

import java.awt.*;
import java.awt.image.*;

public class CustomBrick extends Brick {

    // --- Constructor ---
    public CustomBrick(int x, int y, int width, int height, int hitPoints,String imagePath) {
        super(x, y, width, height, hitPoints, imagePath);
    }
}