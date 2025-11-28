package engine.events;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EventBus {

    private final Map<EventType, List<EventListener>> listeners;

    public EventBus() {
        listeners = new EnumMap<>(EventType.class);
        for (EventType type : EventType.values()) {
            listeners.put(type, new ArrayList<>());
        }
    }

    public void subscribe(EventType type, EventListener listener) {
        listeners.get(type).add(listener);
    }

    public void unsubscribe(EventType type, EventListener listener) {
        listeners.get(type).remove(listener);
    }

    public void publish(Event event) {
        List<EventListener> eventListeners = listeners.get(event.getType());
        for (EventListener listener : eventListeners) {
            listener.handle(event);
        }
    }
}
