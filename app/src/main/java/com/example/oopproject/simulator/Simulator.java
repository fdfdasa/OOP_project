package com.example.oopproject.simulator;

import com.example.oopproject.medBay.Medbay;
import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.squad.Squad;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Simulator {

    private static final int TRAINING_EXP = 2;
    private static final int MAX_TRAINEES = 2;
    private static final double FAIL_CHANCE_MIN = 0.05; // 5%
    private static final double FAIL_CHANCE_MAX = 0.10; // 10%

    private Random random;
    private Scanner scanner;

    public Simulator() {
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }

    // Main training session: pick 2 crew, grant EXP, handle failures
    public void runTraining(Squad squad, Medbay medbay) {
        List<CrewMember> alive = squad.getAliveMembers();

        if (alive.size() < MAX_TRAINEES) {
            System.out.println("Not enough available crew members to train (need at least 2).");
            return;
        }

        System.out.println("\n=== Simulator Training ===");
        List<CrewMember> selected = selectTrainees(alive);

        for (CrewMember member : selected) {
            double failRoll = FAIL_CHANCE_MIN + random.nextDouble() * (FAIL_CHANCE_MAX - FAIL_CHANCE_MIN);
            double roll = random.nextDouble();

            if (roll < failRoll) {
                // Training failed — send to medbay
                System.out.println(member.getId() + " was injured during training! Sent to Medbay.");
                medbay.addToQueue(member);
            } else {
                // Training succeeded — grant EXP
                int levelBefore = member.getLevel();
                member.gainExp(TRAINING_EXP);
                System.out.println(member.getId() + " gained " + TRAINING_EXP + " EXP."
                        + " (EXP: " + member.getExp() + " | Level: " + member.getLevel() + ")");

                if (member.getLevel() > levelBefore) {
                    System.out.println("  >> " + member.getId() + " leveled up to Level " + member.getLevel() + "!");
                }
            }
        }
    }

    // Let the player pick exactly 2 crew members to train
    private List<CrewMember> selectTrainees(List<CrewMember> available) {
        List<CrewMember> selected = new ArrayList<>();

        System.out.println("Select " + MAX_TRAINEES + " crew members to train:");
        while (selected.size() < MAX_TRAINEES) {
            for (int i = 0; i < available.size(); i++) {
                CrewMember m = available.get(i);
                String marker = selected.contains(m) ? " [SELECTED]" : "";
                System.out.println((i + 1) + ". " + m.getId()
                        + " | Lv." + m.getLevel()
                        + " | EXP: " + m.getExp()
                        + " | HP: " + m.getHp() + "/" + m.getMaxHp()
                        + marker);
            }
            System.out.print("Pick crew member " + (selected.size() + 1) + ": ");
            int choice = getPlayerChoice(1, available.size());
            CrewMember pick = available.get(choice - 1);

            if (selected.contains(pick)) {
                System.out.println("Already selected! Pick a different crew member.");
            } else {
                selected.add(pick);
            }
        }

        System.out.println("Training: " + selected.get(0).getId() + " and " + selected.get(1).getId());
        return selected;
    }

    private int getPlayerChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice < min || choice > max)
                    System.out.print("Invalid. Enter (" + min + "-" + max + "): ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid. Enter (" + min + "-" + max + "): ");
            }
        }
        return choice;
    }
}