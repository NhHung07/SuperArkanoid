import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Container;
import javax.swing.JPanel;

public class Brick extends GameObject {
    private List<JPanel> bricks = new ArrayList<>();
    private Container parent;
    private JPanel brick;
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

    public void takeHit() {
        this.hitPoints--;
        if(this.hitPoints == 0) {
            this.isDestroyed();
        }
    };
    public void isDestroyed() {
        /*not really know how to do this one yet */
        if (parent != null && brick != null) {
            parent.remove(brick);
            parent.revalidate();
            parent.repaint();
        }

        if (bricks != null) {
            bricks.remove(this);
        }

        brick = null;
        parent = null;
        bricks = null;
    };
}
