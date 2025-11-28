package engine.events;

import engine.inventory.Skill;

public class SkillEvent extends Event {

    private final String entityId;
    private final Skill skill;

    public SkillEvent(EventType type, String entityId, Skill skill) {
        super(type);
        this.entityId = entityId;
        this.skill = skill;
    }

    public String getEntityId() {
        return entityId;
    }

    public Skill getSkill() {
        return skill;
    }
}
