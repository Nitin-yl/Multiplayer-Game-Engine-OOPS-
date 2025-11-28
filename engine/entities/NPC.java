package engine.entities;

import engine.physics.Vector2;

public class NPC extends Entity {

    public NPC(String name) {
        super(name);
        this.position = new Vector2(-3, 2);
    }

    @Override
    public void update(double dt) {
        // Idle / wandering behavior (simplified)
        // For now, NPC does not move
    }
}
