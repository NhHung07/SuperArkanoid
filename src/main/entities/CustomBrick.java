package main.entities;

import java.awt.*;

public class CustomBrick extends Brick {

    /**
     * create Brick with customizable hitPoints, can delete NormalBrick now if wanted
     */
    public CustomBrick(int x, int y, int width, int height, int hitPoints, String imagePath) {
        super(x, y, width, height, hitPoints, imagePath);
    }

    //get different color base on how many hitPoints left
    private static Color colorType(int hitPoints) {
        switch (hitPoints) {
            case 1:
                return Color.BLUE;
            case 2:
                return Color.RED;
            case 3:
                return new Color(144, 9, 174);
            case 4:
                return new Color(255, 166, 0);
            default:
                return Color.GREEN;
        }
    }

    //rewrite takeHit() to update the color everytimes the brick is hitted
    public void takeHit() {
        this.hitPoints--;
        this.color = colorType(hitPoints);
    }
}