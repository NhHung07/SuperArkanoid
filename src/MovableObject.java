public abstract class MovableObject extends GameObject {
  
    protected float dx;
    protected float dy;
    protected float speed;
    protected float acceleration;
    protected float moveAngle; //input in degree

    public float getDx() {
        return dx;
    }

    public void setDx(float dx) {
        this.dx = dx;
    }

    public float getDy() {
        return dy;
    }

    public void setDy(float dy) {
        this.dy = dy;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float getAcceleration() {
        return acceleration;
    }

    public void setAcceleration(float acceleration) {
        this.acceleration = acceleration;
    }

    public float getMoveAngle() {
        return moveAngle;
    }

    public void setMoveAngle(float moveAngle) {
        this.moveAngle = moveAngle;
    }

    /**
     * normalize angle, get angle to below 360 degrees.
     */
    private void moveAngleNormalization() {
        this.moveAngle %= 360;
    }

    /**
     * get moveAngle from degree to radian.
     * @param moveAngle in degree
     * @return moveAngle in radian
     */
    private float getMoveAngleToRadians(float moveAngle) {
        return moveAngle * (float)Math.PI/180.0f;
    }

    /**
     * get moveAngle from radian to degree.
     * @param moveAngle in radian
     * @return moveAngle in degree
     */
    private float getMoveAngleToDegrees(float moveAngle) {
        return moveAngle * 180.0f/(float)Math.PI;
    }

    /**
     * move method.
     * @param deltaTime is used to calculate velocity and distance
     */
    public void move(long deltaTime) {

        this.speed = this.speed + this.acceleration * deltaTime;

        this.moveAngleNormalization();

        this.dx = this.dx + this.speed * (float)Math.cos(this.getMoveAngleToRadians(moveAngle)) * deltaTime;
        this.dy = this.dy + this.speed * (float)Math.sin(this.getMoveAngleToRadians(moveAngle)) * deltaTime;

        this.addToX((int)this.dx);
        this.addToY((int)this.dy);
    }

    /**
     * update position of object.
     * @param deltaTime idk
     */
    public void update(long deltaTime) {
        move(deltaTime);
    }
}

