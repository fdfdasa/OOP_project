package com.example.oopproject;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.oopproject.playerJob.CrewMember;

import java.util.List;

public class SquadActivity extends AppCompatActivity {

    private ListView lvStorage, lvSquad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_squad);

        lvStorage = findViewById(R.id.lvStorageCrew);
        lvSquad   = findViewById(R.id.lvSquadCrew);
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Tap storage list -> add to squad
        lvStorage.setOnItemClickListener((parent, view, pos, id) -> {
            List<CrewMember> storageCrew = HubActivity.storage.getCrewList();
            if (pos >= storageCrew.size()) return;
            CrewMember member = storageCrew.get(pos);

            if (HubActivity.squad.isFull()) {
                Toast.makeText(this, "Squad is full! (max 4)", Toast.LENGTH_SHORT).show();
                return;
            }
            HubActivity.squad.addMember(member);
            HubActivity.storage.removeCrew(member);
            Toast.makeText(this, member.getId() + " added to squad.", Toast.LENGTH_SHORT).show();
            refresh();
        });

        // Tap squad list -> remove back to storage
        lvSquad.setOnItemClickListener((parent, view, pos, id) -> {
            List<CrewMember> squadMembers = HubActivity.squad.getMembers();
            if (pos >= squadMembers.size()) return;
            CrewMember member = squadMembers.get(pos);

            HubActivity.squad.removeMember(member);
            HubActivity.storage.getCrewList().add(member);
            Toast.makeText(this, member.getId() + " returned to storage.", Toast.LENGTH_SHORT).show();
            refresh();
        });

        refresh();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        // Storage list
        List<CrewMember> storageCrew = HubActivity.storage.getCrewList();
        String[] storageItems = new String[storageCrew.size()];
        for (int i = 0; i < storageCrew.size(); i++) {
            CrewMember m = storageCrew.get(i);
            storageItems[i] = m.getId() + " Lv." + m.getLevel()
                    + " | HP:" + m.getHp() + "/" + m.getMaxHp();
        }
        lvStorage.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, storageItems));

        // Squad list
        List<CrewMember> squadMembers = HubActivity.squad.getMembers();
        String[] squadItems = new String[squadMembers.size()];
        for (int i = 0; i < squadMembers.size(); i++) {
            CrewMember m = squadMembers.get(i);
            squadItems[i] = m.getId() + " Lv." + m.getLevel()
                    + " | HP:" + m.getHp() + "/" + m.getMaxHp()
                    + (m.isAlive() ? "" : " [DOWN]");
        }
        lvSquad.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, squadItems));
    }
}