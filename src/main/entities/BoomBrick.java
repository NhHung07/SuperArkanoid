package main.entities;

import java.util.List;

import main.utils.BrickMaker;

public class BoomBrick extends Brick {

    public BoomBrick(int x, int y, int width, int height) {
        super(x, y, width, height, 1, "src/resources/images/bricks/strongBrick.png");
    }

    @Override
    public boolean isDestroyed() {
        if (this.hitPoints <= 0) {
            //call explode
            return true;
        }
        return false;
    }

    /*@Override
    public void deathSound() {
        this.sound.playSound("add later", false);
    }*/

    public static void exploded(List<Brick> list, int x, int y) {
        // Collect bricks to remove after processing to avoid index issues
        List<Brick> toRemove = new java.util.ArrayList<>();
        // Collect positions of BoomBricks that become destroyed so we can trigger chain explosions
        List<int[]> boomCenters = new java.util.ArrayList<>();

        for (Brick b : list) {
            // If the brick is within one brick-width/length of the explosion center, hit it
            if (Math.abs(b.getX() - x) <= BrickMaker.width
                    && Math.abs(b.getY() - y) <= BrickMaker.length) {
                // apply one hit (center brick was already hit by the ball earlier)
                b.takeHit();
                if (b.isDestroyed()) {
                    toRemove.add(b);
                    if (b instanceof BoomBrick) {
                        // record center for chain reaction
                        boomCenters.add(new int[]{b.getX(), b.getY()});
                    }
                }
            }
        }

        // Remove all destroyed bricks at once
        if (!toRemove.isEmpty()) {
            list.removeAll(toRemove);
            System.out.println("Explosion removed: " + toRemove.size());
        }

        // Trigger chain explosions for any BoomBricks that were destroyed by this explosion
        if (!boomCenters.isEmpty()) {
            for (int[] center : boomCenters) {
                // Defensive: only trigger if the center is not present in the list anymore
                exploded(list, center[0], center[1]);
            }
            System.out.println("Chain explosions triggered: " + boomCenters.size());
        }
    }

    @Override
    public boolean checkCoordinate(int x, int y) {
        return Double.compare(x, this.getX()) == 0
            && Double.compare(y, this.getY()) == 0;  
    }
}