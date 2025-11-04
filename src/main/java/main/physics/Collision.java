package main.physics;

import main.entities.GameObject;

public interface Collision {
    public boolean checkCollision(GameObject other);
}
