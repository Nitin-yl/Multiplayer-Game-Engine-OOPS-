package engine.state;

import engine.core.GameEngine;
import engine.core.GameState;
import engine.entities.Entity;
import engine.entities.Player;
import engine.events.EventBus;
import engine.events.SkillEvent;
import engine.events.EventType;
import engine.inventory.Skill;
import engine.inventory.SkillType;

import java.util.List;

public class PlayState implements GameState {

    private final GameEngine engine;
    private final EventBus eventBus;
    private double timeElapsed = 0.0;

    public PlayState(GameEngine engine) {
        this.engine = engine;
        this.eventBus = engine.getEventBus();
    }

    @Override
    public void enter() {
        System.out.println("=== PLAY STATE ===");
        System.out.println("Game started. Simulating world...");
    }

    @Override
    public void update(double dt) {
        timeElapsed += dt;

        // Example: make the player use a skill after some time
        if (timeElapsed > 1.0) {
            Player player = engine.getLocalPlayer();
            Skill skill = new Skill("fireball_1", "Fireball", SkillType.FIREBALL, 1);
            player.addSkill(skill);
            player.useSkill(skill);

            SkillEvent event = new SkillEvent(EventType.SKILL_USED, player.getId(), skill);
            eventBus.publish(event);

            timeElapsed = 0.0;
        }

        // Example: print entity positions
        List<Entity> entities = engine.getEntities();
        System.out.println("-- Entity positions --");
        for (Entity e : entities) {
            System.out.println(e.getName() + " at " + e.getPosition());
        }
    }

    @Override
    public void render() {
        // Render game world here (console-based demo does nothing)
    }

    @Override
    public void exit() {
        System.out.println("Exiting PlayState...");
    }

    @Override
    public String getName() {
        return "PlayState";
    }
}
