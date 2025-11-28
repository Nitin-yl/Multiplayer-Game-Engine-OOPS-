package engine.state;

import engine.core.GameEngine;
import engine.core.GameState;
import engine.core.GameStateManager;

public class MenuState implements GameState {

    private final GameEngine engine;
    private boolean switched = false;

    public MenuState(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    public void enter() {
        System.out.println("=== MENU STATE ===");
        System.out.println("Press ENTER to start game... (auto-start in this demo)");
    }

    @Override
    public void update(double dt) {
        if (!switched) {
            System.out.println("Switching to PlayState...");
            GameStateManager gsm = engine.getStateManager();
            gsm.changeState(new PlayState(engine));
            switched = true;
        }
    }

    @Override
    public void render() {
        // Could render menu UI here
    }

    @Override
    public void exit() {
        System.out.println("Exiting MenuState...");
    }

    @Override
    public String getName() {
        return "MenuState";
    }
}
