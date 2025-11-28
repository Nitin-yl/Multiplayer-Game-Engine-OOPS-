package engine.events;

public class NetworkEvent extends Event {

    private final String playerId;
    private final String description;

    public NetworkEvent(EventType type, String playerId, String description) {
        super(type);
        this.playerId = playerId;
        this.description = description;
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "NetworkEvent{" + playerId + " " + description + "}";
    }
}
