package engine.entities;

import engine.physics.Vector2;

public class Enemy extends Entity {

    public Enemy(String name) {
        super(name);
        this.position = new Vector2(5, 5);
    }

    @Override
    public void update(double dt) {
        // Simple AI: move towards origin
        Vector2 direction = position.scale(-1).normalized();
        velocity = direction.scale(0.5); // 0.5 unit/sec
        position = position.add(velocity.scale(dt));
    }
}
