package com.example.oopproject.playerJob;

import com.example.oopproject.threat.Threat;

public class Pilot extends CrewMember {
    private double[] extraAttackPercent = {0.20, 0.25, 0.30, 0.40};

    public Pilot(String id, int energy) {
        super(id, energy);
        maxHpProgression = new int[]{15, 20, 25, 30};
        attackProgression = new int[]{5, 8, 10, 15};
        initStats();
    }

    public void extraAttack(Threat target) {
        // Deals % of attack power as an additional attack
        int extraDmg = (int) (attackPower * extraAttackPercent[level]);
        target.setHealth(target.getHealth() - extraDmg);
    }
}