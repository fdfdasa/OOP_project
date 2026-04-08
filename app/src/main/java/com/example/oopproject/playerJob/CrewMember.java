package com.example.oopproject.playerJob;

import com.example.oopproject.threat.Threat;

public abstract class CrewMember {
    protected String id;
    protected int hp;
    protected int maxHp;
    protected int attackPower;
    protected int exp;
    protected int level;
    protected int skillPoints;
    protected int energy;

    public CrewMember(String id, int hp, int maxHp, int attackPower, int exp, int level, int skillPoints, int energy) {
        this.id = id;
        this.hp = hp;
        this.maxHp = maxHp;
        this.attackPower = attackPower;
        this.exp = exp;
        this.level = level;
        this.skillPoints = skillPoints;
        this.energy = energy;
    }

    public String getId() {
        return id;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getExp() {
        return exp;
    }

    public int getLevel() {
        return level;
    }

    public int getSkillPoints() {
        return skillPoints;
    }

    public int getEnergy() {
        return energy;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setSkillPoints(int skillPoints) {
        this.skillPoints = skillPoints;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public void levelUp() {
        level++;
        maxHp += 10;
        hp = maxHp;
        attackPower += 5;
        skillPoints += 5;
        energy += 5;
    }

    public void attack(Threat threat) {
        threat.takeDamage(attackPower, this);
    }

    public void defend(int reduceAmount) {
        int reduced = Math.max(0, getHp() - reduceAmount);
        setHp(reduced);
    }

    public void takeDamage(int damage) {
        int newHp = Math.max(0, getHp() - damage);
        setHp(newHp);
    }

    public void gainExp(int exp) {
        setExp(getExp() + exp);
    }

    public boolean isAlive() {
        return getHp() > 0;
    }

    public void revive() {
        setHp(getMaxHp() / 2); // revive at 50% HP
    }

    public void heal() {
        setHp(Math.min(getHp() + 20, getMaxHp())); // base self-heal of 20
    }
}
