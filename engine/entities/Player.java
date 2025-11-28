package engine.entities;

import engine.inventory.Item;
import engine.inventory.Skill;
import engine.physics.Vector2;

public class Player extends Entity {

    public Player(String name) {
        super(name);
        this.position = new Vector2(0, 0);
    }

    @Override
    public void update(double dt) {
        // Simple movement update
        position = position.add(velocity.scale(dt));
    }

    public void addItem(Item item) {
        if (inventory.addItem(item)) {
            System.out.println("Player " + name + " picked up: " + item.getName());
        }
    }

    public void useSkill(Skill skill) {
        System.out.println("Player " + name + " used skill: " + skill);
    }
}
