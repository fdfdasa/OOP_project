package com.example.oopproject;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.oopproject.playerJob.CrewMember;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimulatorActivity extends AppCompatActivity {

    private static final int TRAINING_EXP = 2;
    private static final double FAIL_CHANCE_MIN = 0.05;
    private static final double FAIL_CHANCE_MAX = 0.10;

    private ListView lvCrew;
    private TextView tvLog;
    private Button btnTrain;

    private List<CrewMember> selected = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulator);

        lvCrew  = findViewById(R.id.lvSimCrew);
        tvLog   = findViewById(R.id.tvSimLog);
        btnTrain = findViewById(R.id.btnTrain);
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        lvCrew.setOnItemClickListener((parent, view, pos, id) -> {
            List<CrewMember> alive = HubActivity.squad.getAliveMembers();
            if (pos >= alive.size()) return;
            CrewMember member = alive.get(pos);

            if (selected.contains(member)) {
                selected.remove(member);
            } else if (selected.size() < 2) {
                selected.add(member);
            } else {
                Toast.makeText(this, "Already selected 2 crew members.", Toast.LENGTH_SHORT).show();
            }
            refreshList();
        });

        btnTrain.setOnClickListener(v -> runTraining());

        refreshList();
    }

    private void runTraining() {
        if (selected.size() < 2) {
            Toast.makeText(this, "Select exactly 2 crew members first.", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder log = new StringBuilder();

        for (CrewMember member : selected) {
            double failThreshold = FAIL_CHANCE_MIN + random.nextDouble() * (FAIL_CHANCE_MAX - FAIL_CHANCE_MIN);
            double roll = random.nextDouble();

            if (roll < failThreshold) {
                HubActivity.medbay.addToQueue(member);
                log.append(member.getId()).append(" was INJURED during training! → Medbay\n");
            } else {
                int levelBefore = member.getLevel();
                member.gainExp(TRAINING_EXP);
                log.append(member.getId()).append(" gained ").append(TRAINING_EXP).append(" EXP")
                        .append(" (Lv.").append(member.getLevel()).append(", EXP:").append(member.getExp()).append(")");
                if (member.getLevel() > levelBefore) {
                    log.append(" ★ LEVEL UP!");
                }
                log.append("\n");
            }
        }

        tvLog.setText(log.toString());
        selected.clear();
        refreshList();
    }

    private void refreshList() {
        List<CrewMember> alive = HubActivity.squad.getAliveMembers();
        String[] items = new String[alive.size()];
        for (int i = 0; i < alive.size(); i++) {
            CrewMember m = alive.get(i);
            String sel = selected.contains(m) ? "✓ " : "   ";
            items[i] = sel + m.getId() + " | Lv." + m.getLevel()
                    + " | EXP: " + m.getExp()
                    + " | HP: " + m.getHp() + "/" + m.getMaxHp();
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        lvCrew.setAdapter(adapter);
    }
}