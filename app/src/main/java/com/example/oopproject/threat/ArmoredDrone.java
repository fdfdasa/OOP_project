package com.example.oopproject.threat;

import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.playerJob.Engineer;

public class ArmoredDrone extends Threat {
    private double resistance;

    public ArmoredDrone(String name, int maxHealth, int attackPower) {
        super(name, maxHealth, attackPower); // Simplified
        this.resistance = 0.8;
    }

    @Override
    public void takeDamage(int damage, CrewMember attacker) {
        int actualDamage;
        if (attacker instanceof Engineer) {
            // Engineer deals reduced damage to this drone
            actualDamage = (int)(damage * (1 - resistance));
        } else {
            actualDamage = damage;
        }
        setHealth(Math.max(0, getHealth() - actualDamage));
    }
}