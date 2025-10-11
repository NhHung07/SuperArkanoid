import java.awt.*;
import java.util.ArrayList;

public class Brick extends GameObject {
    private int hitPoints;
    private int type;
    private Color color;

    // --- Constructor ---
    public Brick(int x, int y, int width, int height,  int hitPoints, int type, Color color) {
        super(x, y, width, height);
        this.hitPoints = hitPoints;
        this.type = type;
        this.color = color;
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

    public void render(Graphics2D g2d) {
        g2d.setColor(getColor());
        g2d.fillRect(getX(), getY(), getWidth(), getHeight());
    }
}
