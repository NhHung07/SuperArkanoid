package main.entities;

import java.awt.*;
import java.awt.image.*;

public class CustomBrick extends Brick {

    /**
     * create Brick with customizable hitPoints
     */
    public CustomBrick(int x, int y, int width, int height, int hitPoints, String imagePath) {
        super(x, y, width, height, hitPoints, imagePath);
    }

    //get different color base on how many hitPoints left
    private static String healthBaseImage(int hitPoints) {
        switch (hitPoints) {
            case 1:
                return "src/resources/images/bricks/normalBrick.png";
            case 2:
                return "";
            case 3:
                return "";
            case 4:
                return "";
            default:
                return "";
        }
    }

    //rewrite takeHit() to update the color everytimes the brick is hitted
    public void takeHit() {
        this.hitPoints--;
        this.setImagePath(healthBaseImage(hitPoints));
    }

    @Override
    public boolean checkCoordinate(int x, int y) {
        return Double.compare(x, this.getX()) == 0
            && Double.compare(y, this.getY()) == 0;  
    }
}