package main.entities;

import java.awt.*;

public class PowerUpBrick extends Brick {
    protected int power_up;

    /**
     * a brick that drop power up upon destroyed
     */
    public PowerUpBrick(int x, int y, int width, int height, int power_up, String imagePath) {
        super(x, y, width,height, 1, imagePath);
        this.power_up = power_up;
    }

    //check xem hết máu chưa, nếu hết sẽ trả true và gọi về hàm dropPowerUp()
    public boolean isDestroy() {
        if(this.hitPoints <= 0) {
            this.dropPowerUp();
            return true;
        } else {
            return false;
        }
    }

    public void dropPowerUp() {
        //the power up will be drop if destroyed base of power_up type, will add later after the power up is coded
    }

    //--- Getter & Setter ---
    public int getPowerUp() {
        return this.power_up;
    }

    public void setPowerUp(int power_up) {
        this.power_up = power_up;
    }
}