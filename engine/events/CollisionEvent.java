package engine.events;

public class CollisionEvent extends Event {

    private final String entityAId;
    private final String entityBId;

    public CollisionEvent(String entityAId, String entityBId) {
        super(EventType.COLLISION);
        this.entityAId = entityAId;
        this.entityBId = entityBId;
    }

    public String getEntityAId() {
        return entityAId;
    }

    public String getEntityBId() {
        return entityBId;
    }

    @Override
    public String toString() {
        return "CollisionEvent{" + entityAId + " <-> " + entityBId + "}";
    }
}
