package engine.events;

import engine.inventory.Item;

public class ItemEvent extends Event {

    private final String entityId;
    private final Item item;

    public ItemEvent(EventType type, String entityId, Item item) {
        super(type);
        this.entityId = entityId;
        this.item = item;
    }

    public String getEntityId() {
        return entityId;
    }

    public Item getItem() {
        return item;
    }
}
