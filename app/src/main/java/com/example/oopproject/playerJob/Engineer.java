package com.example.oopproject.playerJob;

public class Engineer extends CrewMember {

    public Engineer(String id, int energy) {
        super(id, energy);
        maxHpProgression = new int[]{15, 20, 25, 30};
        attackProgression = new int[]{2, 3, 4, 5};
        initStats();
    }

    public void boostDefense(CrewMember member) {
        // Increases a crew member's max HP by 20%
        int boost = (int)(member.getMaxHp() * 0.2);
        member.setMaxHp(member.getMaxHp() + boost);
        member.setHp(member.getHp() + boost); // Give them the health to match the new cap
    }
}