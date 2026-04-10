package com.example.oopproject.playerJob;

public class Scientist extends CrewMember {
    private int[] boostProgression = {1, 2, 3, 4};

    public Scientist(String id, int energy) {
        super(id, energy);
        maxHpProgression = new int[]{10, 15, 20, 25};
        attackProgression = new int[]{2, 3, 4, 5};
        initStats();
    }

    public void boostAttack(CrewMember member) {
        // Increases Atk based on level progression
        member.attackPower += boostProgression[level];
    }
}