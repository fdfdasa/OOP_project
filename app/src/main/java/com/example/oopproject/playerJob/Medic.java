package com.example.oopproject.playerJob;

public class Medic extends CrewMember {

    public Medic(String id, int hp, int maxHp, int attackPower, int exp, int level, int skillPoints, int energy) {
        super(id, hp, maxHp, attackPower, exp, level, skillPoints, energy);
    }

    public void heal(CrewMember member) {
        // Heals a crew member by 30% of their max HP
        int healAmount = (int)(member.getMaxHp() * 0.3);
        member.setHp(Math.min(member.getHp() + healAmount, member.getMaxHp()));
    }
}