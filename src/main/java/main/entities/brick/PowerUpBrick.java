package main.entities.brick;

import main.entities.PowerUp.BallPowerUp.FastBallPowerUp;
import main.entities.PowerUp.BallPowerUp.MultipleBallPowerUp;
import main.entities.PowerUp.PaddlePowerUp.ExpandPaddlePowerUp;
import main.entities.PowerUp.PaddlePowerUp.FastPaddlePowerUp;
import main.entities.PowerUp.PowerUp;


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

    public void dropPowerUp() {
        //the power up will be drop if destroyed base of power_up type
        this.powerUp = null;
        int spawnX = this.getX() + this.getWidth() / 2;;
        int spawnY = this.getY() + this.getHeight() / 2;
        switch (this.power_up) {
            case 1: this.powerUp = new FastBallPowerUp(spawnX, spawnY, 60, 15);
                break;
            case 2: this.powerUp = new FastPaddlePowerUp(spawnX, spawnY, 60, 15);
                break;
            case 3: this.powerUp = new MultipleBallPowerUp(spawnX, spawnY);
                break;
            default:this.powerUp = new ExpandPaddlePowerUp(spawnX, spawnY, 60, 15);
                break;
        }
    }

    //--- Getter & Setter ---
    public PowerUp getPowerUp() {
        return this.powerUp;
    }

    public void setPowerUp(int power_up) {
        this.power_up = power_up;
    }
}