package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;

public abstract class Threat {
    private String name;
    private int health;
    private int maxHealth;
    protected int attackPower;

    // Simplified constructor: health starts at maxHealth automatically
    public Threat(String name, int maxHealth, int attackPower) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attackPower = attackPower;
    }

    public boolean isDefeated() {
        return health <= 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }


    public int getAttackPower() {
        return attackPower;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public abstract void takeDamage(int damage, CrewMember attacker);

    public void takeNormalDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }
}
