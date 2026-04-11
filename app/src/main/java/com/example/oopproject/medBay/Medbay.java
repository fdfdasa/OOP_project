package com.example.oopproject.medBay;

import com.example.oopproject.playerJob.CrewMember;

import java.util.ArrayList;
import java.util.List;

public class Medbay {

    private static final int INITIAL_SLOTS = 2;

    private List<CrewMember> queue;   // injured crew waiting for treatment
    private int slotsRemaining;       // how many can be treated today

    public Medbay() {
        this.queue = new ArrayList<>();
        this.slotsRemaining = INITIAL_SLOTS;
    }

    // Add an injured crew member to the medbay queue
    public void addToQueue(CrewMember member) {
        if (!queue.contains(member)) {
            queue.add(member);
            System.out.println(member.getId() + " has been sent to the Medbay queue.");
        }
    }

    // Recover full HP for a selected crew member (costs 1 slot)
    public boolean treat(CrewMember member) {
        if (!queue.contains(member)) {
            System.out.println(member.getId() + " is not in the Medbay queue.");
            return false;
        }
        if (slotsRemaining <= 0) {
            System.out.println("No Medbay slots remaining for today.");
            return false;
        }

        member.setHp(member.getMaxHp()); // full HP recovery
        queue.remove(member);
        slotsRemaining--;
        System.out.println(member.getId() + " has been fully recovered! ("
                + member.getHp() + "/" + member.getMaxHp() + " HP)");
        return true;
    }

    // Reset slots at the start of a new day
    public void resetDay() {
        slotsRemaining = INITIAL_SLOTS;
        System.out.println("Medbay slots reset. " + INITIAL_SLOTS + " slots available.");
    }

    public List<CrewMember> getQueue() {
        return queue;
    }

    public int getSlotsRemaining() {
        return slotsRemaining;
    }

    public boolean hasQueue() {
        return !queue.isEmpty();
    }

    public boolean isInQueue(CrewMember member) {
        return queue.contains(member);
    }
}