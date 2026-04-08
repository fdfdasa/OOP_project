package com.example.oopproject.playerJob;

public class Soldier extends CrewMember {

    public Soldier(String id, int hp, int maxHp, int attackPower, int exp, int level, int skillPoints, int energy) {
        super(id, hp, maxHp, attackPower, exp, level, skillPoints, energy);
    }

    public boolean isEnrage(int hp) {
        // Returns true if HP is below 30% of max — triggers enrage state
        return hp < (int)(getMaxHp() * 0.3);
    }

    public void enrage() {
        // Increases own attack power by 0.5%
        attackPower += (int)(attackPower * 0.005);
    }
}