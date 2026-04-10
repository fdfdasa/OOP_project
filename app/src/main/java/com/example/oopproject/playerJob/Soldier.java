package com.example.oopproject.playerJob;

public class Soldier extends CrewMember {
    private int[] enrageAtkBuff = {1, 2, 3, 5};
    private boolean hasEnraged = false;

    public Soldier(String id, int energy) {
        super(id, energy);
        maxHpProgression = new int[]{15, 20, 25, 30};
        attackProgression = new int[]{4, 6, 8, 10};
        initStats();
    }

    public void enrage() {
        // When HP is below 50%, increase self Atk (Activate once)
        if (!hasEnraged && getHp() < (maxHp * 0.5)) {
            attackPower += enrageAtkBuff[level];
            hasEnraged = true;
        }
    }
}