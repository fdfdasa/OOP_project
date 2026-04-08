package com.example.oopproject.playerJob;

public class Scientist extends CrewMember {

    public Scientist(String id, int hp, int maxHp, int attackPower, int exp, int level, int skillPoints, int energy) {
        super(id, hp, maxHp, attackPower, exp, level, skillPoints, energy);
    }

    public void boostAttack(CrewMember member) {
        // Temporarily boosts another crew member's attack power by 10
        member.attackPower += 10;
    }
}