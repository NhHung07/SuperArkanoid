public abstract class MovableObject extends GameObject {
<<<<<<< HEAD
    protected float dx;
    protected float dy;
    protected float speed;
    protected float acceleration;
    protected float moveAngle; //input in degree

    /**
     * nomalize angle, get angle to below 360 degrees.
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
     * @param deltaTime used to calculate velocity
     */
    public void move(long deltaTime) {
        this.speed = this.speed + this.acceleration * deltaTime;

        this.moveAngleNormalization();

        this.dx = this.dx + this.speed * (float)Math.cos(this.getMoveAngleToRadians(moveAngle));
        this.dy = this.dy + this.speed * (float)Math.sin(this.getMoveAngleToRadians(moveAngle));

        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * update position of object.
     * @param deltaTime idk
     */
    public void update(long deltaTime) {
        move(deltaTime);
    }
=======
    private float dx;
    private float dy;

    public void move() {}
>>>>>>> main
}
