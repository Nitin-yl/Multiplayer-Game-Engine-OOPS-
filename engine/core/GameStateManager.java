package engine.core;

public class GameStateManager {

    private GameState currentState;

    public void changeState(GameState newState) {
        if (currentState != null) {
            currentState.exit();
        }
        currentState = newState;
        if (currentState != null) {
            currentState.enter();
        }
    }

    public void update(double dt) {
        if (currentState != null) {
            currentState.update(dt);
        }
    }

    public void render() {
        if (currentState != null) {
            currentState.render();
        }
    }

    public GameState getCurrentState() {
        return currentState;
    }
}
