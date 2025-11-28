package engine.network;

import engine.events.EventBus;
import engine.events.EventType;
import engine.events.NetworkEvent;

import java.util.HashMap;
import java.util.Map;

public class NetworkManager {

    private final EventBus eventBus;
    private final Map<String, PlayerSession> sessions;

    public NetworkManager(EventBus eventBus) {
        this.eventBus = eventBus;
        this.sessions = new HashMap<>();
    }

    public void connectPlayer(String playerId, String address) {
        PlayerSession session = new PlayerSession(playerId, address);
        sessions.put(playerId, session);
        System.out.println("Player connected: " + playerId + " @ " + address);

        NetworkEvent event = new NetworkEvent(EventType.NETWORK_PLAYER_JOINED, playerId, "joined");
        eventBus.publish(event);
    }

    public void disconnectPlayer(String playerId) {
        sessions.remove(playerId);
        System.out.println("Player disconnected: " + playerId);
        NetworkEvent event = new NetworkEvent(EventType.NETWORK_PLAYER_LEFT, playerId, "left");
        eventBus.publish(event);
    }

    public void sendMessage(NetworkMessage message) {
        System.out.println("Sending message from " + message.getSenderId() + ": " + message.getPayload());
    }

    public void broadcast(String payload) {
        for (String playerId : sessions.keySet()) {
            sendMessage(new NetworkMessage(playerId, payload));
        }
    }

    public void update(double dt) {
        // In a real engine, you would poll socket, process packets, etc.
    }
}
