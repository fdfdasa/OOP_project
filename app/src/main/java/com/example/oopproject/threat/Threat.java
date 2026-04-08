package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;

public abstract class Threat {
    private String name;
    private int health;
    private int maxHealth;
    protected int attackPower;

    public Threat(String name, int health, int maxHealth, int attackPower) {
        this.name = name;
        this.health = health;
        this.maxHealth = maxHealth;
        this.attackPower = attackPower;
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

    public void takeNormalDamage(int damage) {
        int newHealth = Math.max(0, health - damage);
        setHealth(newHealth);
    }

    public abstract void takeDamage(int damage, CrewMember attacker);

    public boolean isDefeated() {
        return health <= 0;
    }
}
