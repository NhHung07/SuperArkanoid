import java.awt.*;
import java.util.ArrayList;

public class Brick extends GameObject {
    private int hitPoints;
    private int type;
    
    public int pix = 50;

    public Brick(Container parent, int x, int y) {
        this.parent = parent;
        this.brick = new JPanel();
        this.brick.setBackground(Color.WHITE);
        this.brick.setBounds(x, y, pix, pix);
        this.hitPoints = 1;
        this.type = 1;
        bricks.add(brick);
    }

    // --- Giảm số hitPoints khi bị bóng va chạm ---
    public void takeHit() {
        if (hitPoints > 0) {
            hitPoints--;
        }
    }

    // --- Kiểm tra xem gạch đã bị phá hủy hay chưa ---
    public boolean isDestroyed() {
        return hitPoints <= 0;
    }

    // --- Getter & Setter ---
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
