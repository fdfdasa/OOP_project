package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.playerJob.Soldier;

public class ShieldBeast extends Threat {

    private double resistance;

    public ShieldBeast(String name, int health, int maxHealth, int attackPower) {
        super(name, health, maxHealth, attackPower);
        this.resistance = 0.8;
    }

    public double getResistance() {
        return resistance;
    }

    public void takeDamage(int damage, CrewMember attacker) {
        int actualDamage;
        if (attacker instanceof Soldier) {
            actualDamage = (int)(damage * (1 - resistance));
        } else {
            actualDamage = damage;
        }
        int newHealth = Math.max(0, getHealth() - actualDamage);
        setHealth(newHealth);
    }
}