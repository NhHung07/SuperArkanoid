package main.java.main.entities;

import main.java.main.entities.PowerUp.PaddlePowerUp.ExpandPaddlePowerUp;
import main.java.main.entities.PowerUp.PowerUp;

import java.util.List;

public class PowerUpBrick extends Brick {
    protected int power_up;
    protected PowerUp powerUp;

    /**
     * a brick that drop power up upon destroyed
     */
    public PowerUpBrick(int x, int y, int width, int height, int power_up, String imagePath) {
        super(x, y, width,height, 1, imagePath);
        this.power_up = power_up;
    }

    //check xem hết máu chưa, nếu hết sẽ trả true và gọi về hàm dropPowerUp()
    @Override
    public boolean isDestroyed() {
        if(this.hitPoints <= 0) {
            this.dropPowerUp();
            this.deathSound();
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean checkCoordinate(int x, int y) {
        return Double.compare(x, this.getX()) == 0
            && Double.compare(y, this.getY()) == 0;  
    }

    public void dropPowerUp() {
        //the power up will be drop if destroyed base of power_up type
        //add later, don't really know how to drop difference power up yet
    }

    //--- Getter & Setter ---
    public PowerUp getPowerUp() {
        return this.powerUp;
    }

    public void setPowerUp(int power_up) {
        this.power_up = power_up;
    }
}