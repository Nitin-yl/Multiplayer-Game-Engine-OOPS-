package engine.physics;

import engine.entities.Entity;

import java.util.List;

public class PhysicsEngine {

    public void update(List<Entity> entities, double dt) {
        for (Entity e : entities) {
            Vector2 pos = e.getPosition();
            Vector2 vel = e.getVelocity();
            e.setPosition(pos.add(vel.scale(dt)));
        }
    }
}
