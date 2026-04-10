package com.example.oopproject.playerJob;

public class Medic extends CrewMember {
    private int[] healProgression = {3, 5, 8, 10};

    public Medic(String id, int energy) {
        super(id, energy);
        maxHpProgression = new int[]{5, 10, 15, 20};
        attackProgression = new int[]{1, 2, 3, 4};
        initStats();
    }

    public void heal(CrewMember member) {
        // Recovers HP based on level progression
        member.setHp(member.getHp() + healProgression[level]);
    }
}