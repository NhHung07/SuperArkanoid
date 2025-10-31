package main.entities;

import main.entities.PowerUp.PaddlePowerUp.ExpandPaddlePowerUp;
import main.entities.PowerUp.PowerUp;

import java.util.List;

public class PowerUpBrick extends Brick {
    protected int power_up;
    protected List<PowerUp> powerUps;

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

    public void dropPowerUp() {
        //the power up will be drop if destroyed base of power_up type
        powerUps.add(new ExpandPaddlePowerUp(
                    this.getX() + this.getWidth() / 2 - 15,
                    this.getY() + this.getHeight() / 2,
                    40, 40, 5000
        ));
    }

    //--- Getter & Setter ---
    public List<PowerUp> getPowerUp() {
        return this.powerUps;
    }

    public void setPowerUp(int power_up) {
        this.power_up = power_up;
    }
}