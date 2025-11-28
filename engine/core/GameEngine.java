package engine.core;

import engine.entities.Entity;
import engine.entities.Player;
import engine.entities.Enemy;
import engine.entities.NPC;
import engine.events.EventBus;
import engine.physics.CollisionManager;
import engine.physics.PhysicsEngine;
import engine.network.NetworkManager;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {

    private boolean running;

    private final GameStateManager stateManager;
    private final EventBus eventBus;
    private final PhysicsEngine physicsEngine;
    private final CollisionManager collisionManager;
    private final NetworkManager networkManager;

    // Shared game objects (for PlayState)
    private final List<Entity> entities;
    private Player localPlayer;

    public GameEngine() {
        this.stateManager = new GameStateManager();
        this.eventBus = new EventBus();
        this.physicsEngine = new PhysicsEngine();
        this.collisionManager = new CollisionManager(eventBus);
        this.networkManager = new NetworkManager(eventBus);
        this.entities = new ArrayList<>();
    }

    public void init() {
        // Sample entities
        localPlayer = new Player("Player1");
        Enemy enemy = new Enemy("Enemy1");
        NPC npc = new NPC("NPC1");

        entities.add(localPlayer);
        entities.add(enemy);
        entities.add(npc);

        // Connect local player to "multiplayer"
        networkManager.connectPlayer(localPlayer.getId(), "127.0.0.1");

        // Initial state = Menu
        stateManager.changeState(new engine.state.MenuState(this));
    }

    public void run() {
        running = true;
        final double dt = 1.0 / 5.0; // lower FPS to avoid huge console spam
        long lastTime = System.nanoTime();
        double accumulator = 0.0;
        int iterations = 0;

        while (running && iterations < 20) { // stop after some iterations for demo
            long now = System.nanoTime();
            double frameTime = (now - lastTime) / 1_000_000_000.0;
            lastTime = now;
            accumulator += frameTime;

            while (accumulator >= dt) {
                update(dt);
                accumulator -= dt;
                iterations++;
            }
            render();

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("GameEngine stopped.");
    }

    private void update(double dt) {
        // Physics + collisions
        physicsEngine.update(entities, dt);
        collisionManager.checkCollisions(entities);

        // Network simulation (basic)
        networkManager.update(dt);

        // State update
        stateManager.update(dt);

        // Update entities
        for (Entity e : entities) {
            e.update(dt);
        }
    }

    private void render() {
        stateManager.render();
    }

    public void stop() {
        running = false;
    }

    // Getters used by states

    public GameStateManager getStateManager() {
        return stateManager;
    }

    public EventBus getEventBus() {
        return eventBus;
    }

    public PhysicsEngine getPhysicsEngine() {
        return physicsEngine;
    }

    public CollisionManager getCollisionManager() {
        return collisionManager;
    }

    public NetworkManager getNetworkManager() {
        return networkManager;
    }

    public List<Entity> getEntities() {
        return entities;
    }

    public Player getLocalPlayer() {
        return localPlayer;
    }
}
