package com.example.oopproject.playerJob;

public class Engineer extends CrewMember {

    public Engineer(String id, int hp, int maxHp, int attackPower, int exp, int level, int skillPoints, int energy) {
        super(id, hp, maxHp, attackPower, exp, level, skillPoints, energy);
    }

    public void boostDefense(CrewMember member) {
        // Increases a crew member's effective HP by 20%
        int boosted = (int)(member.getMaxHp() * 0.2);
        member.setHp(Math.min(member.getHp() + boosted, member.getMaxHp()));
    }
}