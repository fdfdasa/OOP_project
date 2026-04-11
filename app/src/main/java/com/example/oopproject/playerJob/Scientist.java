package com.example.oopproject.playerJob;

import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;

public class Scientist extends CrewMember {
    private int[] boostProgression = {1, 2, 3, 4};

    // Tracks active buffs: CrewMember -> {boostAmount, turnsRemaining}
    private Map<CrewMember, int[]> activeBuffs = new HashMap<>();

    public Scientist(String id, int energy) {
        super(id, energy);
        maxHpProgression = new int[]{10, 15, 20, 25};
        attackProgression = new int[]{2, 3, 4, 5};
        initStats();
    }

    // Call this at the START of each turn to tick down and rollback expired buffs
    public void tickBuffs() {
        Iterator<Map.Entry<CrewMember, int[]>> it = activeBuffs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<CrewMember, int[]> entry = it.next();
            CrewMember target = entry.getKey();
            int[] data = entry.getValue(); // data[0] = boostAmount, data[1] = turnsLeft

            data[1]--; // decrement turns

            if (data[1] <= 0) {
                // Rollback the boost
                target.attackPower -= data[0];
                System.out.println(target.getId() + "'s attack boost from Scientist has worn off.");
                it.remove();
            }
        }
    }

    public void boostAttack(CrewMember member) {
        int boost = boostProgression[level];

        // If this member already has a buff, rollback first, then reapply fresh
        if (activeBuffs.containsKey(member)) {
            int[] existing = activeBuffs.get(member);
            member.attackPower -= existing[0];
            System.out.println(member.getId() + "'s existing boost refreshed.");
        }

        member.attackPower += boost;
        activeBuffs.put(member, new int[]{boost, 2}); // 2 turns duration
        System.out.println(member.getId() + "'s attack boosted by " + boost + " for 2 turns.");
    }
}