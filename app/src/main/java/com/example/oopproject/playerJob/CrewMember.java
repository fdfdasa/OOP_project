package com.example.oopproject.playerJob;

import com.example.oopproject.threat.Threat;

public abstract class CrewMember {
    protected String id;
    protected int exp;
    protected int level;
    protected int skillPoints;
    protected int energy;

    protected int hp;
    protected int maxHp;
    protected int attackPower;

    // Stat progressions initialized by subclasses: [Lv0, Lv1, Lv2, Lv3]
    protected int[] maxHpProgression;
    protected int[] attackProgression;

    public CrewMember(String id, int energy) {
        this.id = id;
        this.energy = energy;
        this.level = 0;
        this.exp = 0;
        this.skillPoints = 5; // Initial SP
    }

    protected void initStats() {
        this.maxHp = maxHpProgression[0];
        this.hp = this.maxHp;
        this.attackPower = attackProgression[0];
    }

    public void gainExp(int amount) {
        int[] xpRequired = {3, 5, 10, 0}; // 0 at the end because Lv3 is max
        this.exp += amount;

        while (level < 3 && exp >= xpRequired[level]) {
            exp -= xpRequired[level];
            level++;
            updateStatsForLevel();
        }

        if (level == 3) {
            exp = 0; // Cap exp at max level
        }
    }

    protected void updateStatsForLevel() {
        int oldMaxHp = maxHp;
        maxHp = maxHpProgression[level];
        attackPower = attackProgression[level];
        // Heal by the amount of Max HP gained
        hp += Math.max(0, maxHp - oldMaxHp);
    }

    public void attack(Threat threat) {
        // This now triggers the resistance logic in your Threat subclasses
        threat.takeDamage(this.attackPower, this);

        // Basic attack still gains 1 SP (Max 10)
        skillPoints = Math.min(10, skillPoints + 1);
    }

    public void takeDamage(int damage) {
        int newHp = Math.max(0, getHp() - damage);
        setHp(newHp);
    }

    public boolean isAlive() {
        return getHp() > 0;
    }

    // --- Getters & Setters ---
    public String getId() { return id; }
    public int getExp() { return exp; }
    public int getLevel() { return level; }
    public int getSkillPoints() { return skillPoints; }
    public int getEnergy() { return energy; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAttackPower() { return attackPower; }

    public void setExp(int exp) { this.exp = exp; }
    public void setLevel(int level) { this.level = level; }
    public void setSkillPoints(int skillPoints) { this.skillPoints = skillPoints; }
    public void setEnergy(int energy) { this.energy = energy; }
    public void setHp(int hp) { this.hp = Math.max(0, Math.min(hp, maxHp)); }
    public void setMaxHp(int maxHp) { this.maxHp = maxHp; }
}