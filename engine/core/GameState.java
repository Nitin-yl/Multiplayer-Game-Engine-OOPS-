package engine.core;

public interface GameState {
    void enter();
    void update(double dt);
    void render();
    void exit();
    String getName();
}
