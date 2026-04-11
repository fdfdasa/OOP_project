package com.example.oopproject.mission;

import com.example.oopproject.playerJob.*;
import com.example.oopproject.threat.Threat;
import com.example.oopproject.squad.Squad;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Mission {

    private Squad squad;
    private Threat threat;
    private int turnNumber;
    private Scanner scanner;
    private Random random;

    public Mission(Squad squad, Threat threat) {
        this.squad = squad;
        this.threat = threat;
        this.turnNumber = 0;
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    public void start() {
        System.out.println("=== Mission Started ===");
        System.out.println("Threat: " + threat.getName() + " | HP: " + threat.getHealth() + "/" + threat.getMaxHealth());
        while (!isFinished()) {
            turnNumber++;
            System.out.println("\n--- Turn " + turnNumber + " ---");
            executeTurn();
        }
        endMission();
    }

    public void executeTurn() {
        // Tick Scientist buffs at the start of each turn
        for (CrewMember member : squad.getAliveMembers()) {
            if (member instanceof Scientist) {
                ((Scientist) member).tickBuffs();
            }
        }

        // Refill 1 SP for each alive member
        for (CrewMember member : squad.getAliveMembers()) {
            member.setSkillPoints(Math.min(10, member.getSkillPoints() + 1));
        }

        crewTurn();

        if (!threat.isDefeated()) {
            threatTurn();
        }
    }

    public void crewTurn() {
        for (CrewMember member : squad.getAliveMembers()) {
            if (threat.isDefeated()) break;

            System.out.println("\n" + member.getId() + "'s turn | HP: " + member.getHp() + "/" + member.getMaxHp()
                    + " | SP: " + member.getSkillPoints() + " | ATK: " + member.getAttackPower());

            // Soldier has no choosable skill — skip skill menu for them
            if (member instanceof Soldier) {
                System.out.println("1. Basic Attack");
                int choice = getPlayerChoice(1, 1);
                performBasicAttack(member);
            } else {
                System.out.println("1. Basic Attack");
                System.out.println("2. Use Skill (costs 1 SP)");
                int choice = getPlayerChoice(1, 2);

                if (choice == 1) {
                    performBasicAttack(member);
                } else {
                    if (member.getSkillPoints() <= 0) {
                        System.out.println("Not enough SP! Basic attacking instead.");
                        performBasicAttack(member);
                    } else {
                        useSkill(member);
                        member.setSkillPoints(member.getSkillPoints() - 1);
                    }
                }
            }
        }
    }

    private void performBasicAttack(CrewMember member) {
        if (member instanceof Pilot) {
            // Pilot hits the single threat 3 times: 1 selected + 2 "random" (same threat)
            Pilot pilot = (Pilot) member;
            System.out.println(member.getId() + " attacks " + threat.getName() + " (main hit)!");
            pilot.attack(threat);
            System.out.println(member.getId() + " strikes again! (random hit 1)");
            pilot.attack(threat);
            if (!threat.isDefeated()) {
                System.out.println(member.getId() + " strikes again! (random hit 2)");
                pilot.attack(threat);
            }
        } else {
            member.attack(threat);
            System.out.println(member.getId() + " attacks " + threat.getName() + " for " + member.getAttackPower() + " damage!");
        }
        System.out.println(threat.getName() + " HP: " + threat.getHealth() + "/" + threat.getMaxHealth());
    }

    private void useSkill(CrewMember member) {
        if (member instanceof Pilot) {
            Pilot pilot = (Pilot) member;
            pilot.extraAttack(threat);
            System.out.println(member.getId() + " uses Extra Attack on " + threat.getName() + "!");
            System.out.println(threat.getName() + " HP: " + threat.getHealth() + "/" + threat.getMaxHealth());

        } else if (member instanceof Engineer) {
            Engineer engineer = (Engineer) member;
            System.out.println("Choose a crew member to boost defense:");
            CrewMember target = chooseCrewMember();
            engineer.boostDefense(target);
            System.out.println(member.getId() + " boosts " + target.getId() + "'s max HP by 20%! (now " + target.getMaxHp() + ")");

        } else if (member instanceof Medic) {
            Medic medic = (Medic) member;
            System.out.println("Choose a crew member to heal:");
            CrewMember target = chooseCrewMember();
            int hpBefore = target.getHp();
            medic.heal(target);
            System.out.println(member.getId() + " heals " + target.getId() + " for " + (target.getHp() - hpBefore) + " HP! (now " + target.getHp() + ")");

        } else if (member instanceof Scientist) {
            Scientist scientist = (Scientist) member;
            System.out.println("Choose a crew member to boost attack:");
            CrewMember target = chooseCrewMember();
            scientist.boostAttack(target);
        }
        // Soldier is handled automatically — no case needed here
    }

    public void threatTurn() {
        System.out.println("\n" + threat.getName() + "'s turn!");
        if (random.nextDouble() < 0.4) {
            threatAOE();
        } else {
            threatSingleAttack();
        }
    }

    private void threatAOE() {
        System.out.println(threat.getName() + " uses AOE attack!");
        for (CrewMember member : squad.getAliveMembers()) {
            int aoeDamage = (int)(member.getMaxHp() * 0.3);
            member.takeDamage(aoeDamage);
            System.out.println(member.getId() + " takes " + aoeDamage + " damage! HP: " + member.getHp() + "/" + member.getMaxHp());
        }
    }

    private void threatSingleAttack() {
        CrewMember target = chooseThreatTarget();
        int damage = threat.getAttackPower();
        target.takeDamage(damage);
        System.out.println(threat.getName() + " attacks " + target.getId() + " for " + damage + " damage!");
        System.out.println(target.getId() + " HP: " + target.getHp() + "/" + target.getMaxHp());
    }

    private CrewMember chooseThreatTarget() {
        List<CrewMember> alive = squad.getAliveMembers();
        double roll = random.nextDouble();
        double cumulative = 0;

        for (CrewMember member : alive) {
            double weight;
            if (member instanceof Engineer) weight = 0.55;
            else if (member instanceof Pilot) weight = 0.25;
            else weight = 0.20 / 3.0;
            cumulative += weight;
            if (roll < cumulative) return member;
        }
        return alive.get(alive.size() - 1);
    }

    private CrewMember chooseCrewMember() {
        List<CrewMember> alive = squad.getAliveMembers();
        for (int i = 0; i < alive.size(); i++) {
            System.out.println((i + 1) + ". " + alive.get(i).getId()
                    + " HP: " + alive.get(i).getHp() + "/" + alive.get(i).getMaxHp());
        }
        int choice = getPlayerChoice(1, alive.size());
        return alive.get(choice - 1);
    }

    private int getPlayerChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            System.out.print("Enter choice (" + min + "-" + max + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again.");
            }
        }
        return choice;
    }

    public boolean isFinished() {
        return threat.isDefeated() || squad.getAliveMembers().isEmpty();
    }

    public boolean endMission() {
        if (threat.isDefeated()) {
            System.out.println("\n=== Mission Success! " + threat.getName() + " defeated! ===");
            return true;
        } else {
            System.out.println("\n=== Mission Failed! All crew members are down! ===");
            return false;
        }
    }
}