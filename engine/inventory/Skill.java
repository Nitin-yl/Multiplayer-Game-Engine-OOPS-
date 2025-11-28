package engine.inventory;

public class Skill {

    private final String id;
    private final String name;
    private final SkillType type;
    private int level;

    public Skill(String id, String name, SkillType type, int level) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.level = level;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public SkillType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public void upgrade() {
        level++;
    }

    @Override
    public String toString() {
        return name + " (Lvl " + level + ")";
    }
}
