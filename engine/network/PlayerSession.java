package engine.network;

public class PlayerSession {

    private final String playerId;
    private final String address;

    public PlayerSession(String playerId, String address) {
        this.playerId = playerId;
        this.address = address;
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getAddress() {
        return address;
    }
}
