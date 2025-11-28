package engine.physics;

public class PhysicsBody {

    private double mass;
    private double friction;

    public PhysicsBody(double mass, double friction) {
        this.mass = mass;
        this.friction = friction;
    }

    public double getMass() {
        return mass;
    }

    public double getFriction() {
        return friction;
    }
}
