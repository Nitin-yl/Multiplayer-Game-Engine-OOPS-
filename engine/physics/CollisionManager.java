package engine.physics;

import engine.entities.Entity;
import engine.events.CollisionEvent;
import engine.events.EventBus;
import engine.events.EventType;

import java.util.List;

public class CollisionManager {

    private final EventBus eventBus;

    public CollisionManager(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void checkCollisions(List<Entity> entities) {
        int size = entities.size();
        for (int i = 0; i < size; i++) {
            Entity a = entities.get(i);
            for (int j = i + 1; j < size; j++) {
                Entity b = entities.get(j);
                if (a.getCollider().isColliding(b.getCollider())) {
                    CollisionEvent event = new CollisionEvent(a.getId(), b.getId());
                    System.out.println("Collision detected: " + event);
                    eventBus.publish(event);
                }
            }
        }
    }
}
