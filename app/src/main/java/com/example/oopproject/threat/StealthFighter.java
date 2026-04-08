package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.playerJob.Pilot;

public class StealthFighter extends Threat {

    private double resistance;

    public StealthFighter(String name, int health, int maxHealth, int attackPower) {
        super(name, health, maxHealth, attackPower);
        this.resistance = 0.8; // 80% resistance against Pilot
    }

    public double getResistance() {
        return resistance;
    }

    public void takeDamage(int damage, CrewMember attacker) {
        int actualDamage;
        if (attacker instanceof Pilot) {
            // Pilot deals reduced damage due to high resistance
            actualDamage = (int)(damage * (1 - resistance)); // only 20% damage gets through
        } else {
            // All other classes deal full damage
            actualDamage = damage;
        }
        int newHealth = Math.max(0, getHealth() - actualDamage);
        setHealth(newHealth);
    }
}