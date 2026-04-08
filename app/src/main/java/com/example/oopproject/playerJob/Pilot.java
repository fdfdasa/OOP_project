package com.example.oopproject.playerJob;

import com.example.oopproject.threat.Threat;

public class Pilot extends CrewMember {

    public Pilot(String id, int hp, int maxHp, int attackPower, int exp, int level, int skillPoints, int energy) {
        super(id, hp, maxHp, attackPower, exp, level, skillPoints, energy);
    }

    public void extraAttack(Threat target) {
        target.setHealth(target.getHealth() - attackPower);
    }
}
