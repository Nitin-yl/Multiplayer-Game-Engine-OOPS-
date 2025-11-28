package engine.network;

public class NetworkMessage {

    private final String senderId;
    private final String payload;

    public NetworkMessage(String senderId, String payload) {
        this.senderId = senderId;
        this.payload = payload;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getPayload() {
        return payload;
    }
}
