package com.example.oopproject;

import com.example.oopproject.mission.Mission;
import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.squad.Squad;
import com.example.oopproject.storage.Storage;
import com.example.oopproject.threat.Threat;

public class MissionControl {
    private Storage storage;
    private Squad activeSquad;

    public MissionControl() {
        this.storage = new Storage();
        this.activeSquad = new Squad(4);
    }

    public void recruitMember(Storage.Role role) {
        storage.createCrewMember(role);
    }

    public void addMemberToSquad(CrewMember id) {
        CrewMember target = null;
        for (CrewMember member : storage.getCrewList()) {
            if (member.getId().equals(id)) {
                target = member;
                break;
            }
        }

        if (target != null && !activeSquad.isFull()) {
            activeSquad.addMember(target);
            storage.removeCrew(target);
        } else {
            System.out.println("Member not found or squad is full.");
        }
    }

    public void removeMemberFromSquad(CrewMember id) {
        CrewMember target = null;
        for (CrewMember member : activeSquad.getMembers()) {
            if (member.getId().equals(id)) {
                target = member;
                break;
            }
        }

        if (target != null) {
            activeSquad.removeMember(target);
        }
    }

    public void launchMission(Squad squad, Threat threat) {
        if (squad.isEmpty()) {
            System.out.println("Squad is empty! Cannot launch a mission.");
            return;
        }
        Mission mission = new Mission(squad, threat);
        mission.start();
    }

}
