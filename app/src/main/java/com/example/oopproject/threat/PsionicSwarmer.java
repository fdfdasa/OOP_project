package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.playerJob.Scientist;

public class PsionicSwarmer extends Threat {

    private double resistance;

    public PsionicSwarmer(String name, int health, int maxHealth, int attackPower) {
        super(name, health, maxHealth, attackPower);
        this.resistance = 0.8;
    }

    public double getResistance() {
        return resistance;
    }

    public void takeDamage(int damage, CrewMember attacker) {
        int actualDamage;
        if (attacker instanceof Scientist) {
            actualDamage = (int)(damage * (1 - resistance));
        } else {
            actualDamage = damage;
        }
        int newHealth = Math.max(0, getHealth() - actualDamage);
        setHealth(newHealth);
    }
}