package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;

public class VoidStalker extends Threat {

    private double resistance;

    public VoidStalker(String name, int health, int maxHealth, int attackPower) {
        super(name, health, maxHealth, attackPower);
        this.resistance = 0.35;
    }

    public double getResistance() {
        return resistance;
    }

    public void takeDamage(int damage, CrewMember attacker) {
        int actualDamage = (int)(damage * (1 - resistance));
        int newHealth = Math.max(0, getHealth() - actualDamage);
        setHealth(newHealth);
    }
}