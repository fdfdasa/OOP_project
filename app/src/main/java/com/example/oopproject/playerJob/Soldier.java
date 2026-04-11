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

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);
        // Auto-trigger enrage when HP drops below 30% (once per battle)
        if (!hasEnraged && getHp() > 0 && getHp() < (maxHp * 0.3)) {
            attackPower += enrageAtkBuff[level];
            hasEnraged = true;
            System.out.println(id + " ENRAGES! Attack power increased by " + enrageAtkBuff[level] + "! (now " + attackPower + ")");
        }
    }

    // Call this between battles to reset enrage state
    public void resetEnrage() {
        hasEnraged = false;
    }

    public boolean hasEnraged() {
        return hasEnraged;
    }
}
