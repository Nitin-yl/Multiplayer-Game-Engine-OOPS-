package engine.physics;

import engine.entities.Entity;

public class AABBCollider implements Collider {

    private final Entity entity;
    private double width;
    private double height;

    public AABBCollider(Entity entity, double width, double height) {
        this.entity = entity;
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean isColliding(Collider other) {
        if (!(other instanceof AABBCollider)) return false;

        AABBCollider o = (AABBCollider) other;

        double ax1 = entity.getPosition().x;
        double ay1 = entity.getPosition().y;
        double ax2 = ax1 + width;
        double ay2 = ay1 + height;

        double bx1 = o.entity.getPosition().x;
        double by1 = o.entity.getPosition().y;
        double bx2 = bx1 + o.width;
        double by2 = by1 + o.height;

        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }
}
