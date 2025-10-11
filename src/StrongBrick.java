import java.awt.*;

public class StrongBrick extends Brick {
    /**
     * create unbreakable brick as an outline for future maps
     */
    public StrongBrick(int x, int y, int width, int height) {
        super(x, y, width, height, -1, Color.gray);
    }

    /*note: đáng ra gạch này sẽ không chịu damage, nhưng t làm thế để trêu ngươi đứa nào gà quá (aka tao =)))) )
    public void takeHit() {
        this.hitPoints--;
        if (this.hitPoints <= -128) {
            this.hitPoints = -1;
            //make a sound to trigger the player, rick roll maybe
        }
    }*/

    //gạch này không thể bị phá hủy
    public boolean isDestroyed() {
        return false;
    }
}
