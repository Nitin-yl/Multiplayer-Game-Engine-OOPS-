package engine.entities;

import engine.inventory.Inventory;
import engine.inventory.Skill;
import engine.physics.AABBCollider;
import engine.physics.Collider;
import engine.physics.PhysicsBody;
import engine.physics.Vector2;
import engine.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public abstract class Entity {

    protected final String id;
    protected String name;
    protected Vector2 position;
    protected Vector2 velocity;
    protected PhysicsBody body;
    protected Collider collider;
    protected Inventory inventory;
    protected List<Skill> skills;

    public Entity(String name) {
        this.id = IdGenerator.nextId();
        this.name = name;
        this.position = new Vector2(0, 0);
        this.velocity = new Vector2(0, 0);
        this.body = new PhysicsBody(1.0, 0.1);
        this.collider = new AABBCollider(this, 1.0, 1.0);
        this.inventory = new Inventory(20); // capacity
        this.skills = new ArrayList<>();
    }

    public abstract void update(double dt);

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Vector2 getPosition() {
        return position;
    }

    public void setPosition(Vector2 position) {
        this.position = position;
    }

    public Vector2 getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector2 velocity) {
        this.velocity = velocity;
    }

    public PhysicsBody getBody() {
        return body;
    }

    public Collider getCollider() {
        return collider;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public void addSkill(Skill skill) {
        skills.add(skill);
    }
}
