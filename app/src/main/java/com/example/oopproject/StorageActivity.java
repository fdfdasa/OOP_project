package com.example.oopproject;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.oopproject.playerJob.CrewMember;
import com.example.oopproject.storage.Storage;

import java.util.List;

public class StorageActivity extends AppCompatActivity {

    private ListView lvCrew;
    private TextView tvCount;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_storage);

        lvCrew = findViewById(R.id.lvCrewList);
        tvCount = findViewById(R.id.tvCrewCount);

        Button btnPilot     = findViewById(R.id.btnRecruitPilot);
        Button btnEngineer  = findViewById(R.id.btnRecruitEngineer);
        Button btnMedic     = findViewById(R.id.btnRecruitMedic);
        Button btnScientist = findViewById(R.id.btnRecruitScientist);
        Button btnSoldier   = findViewById(R.id.btnRecruitSoldier);
        Button btnBack      = findViewById(R.id.btnBack);

        btnPilot.setOnClickListener(v     -> recruit(Storage.Role.PILOT));
        btnEngineer.setOnClickListener(v  -> recruit(Storage.Role.ENGINEER));
        btnMedic.setOnClickListener(v     -> recruit(Storage.Role.MEDIC));
        btnScientist.setOnClickListener(v -> recruit(Storage.Role.SCIENTIST));
        btnSoldier.setOnClickListener(v   -> recruit(Storage.Role.SOLDIER));
        btnBack.setOnClickListener(v      -> finish());

        refreshList();
    }

    private void recruit(Storage.Role role) {
        CrewMember m = HubActivity.storage.createCrewMember(role);
        if (m != null) {
            Toast.makeText(this, m.getId() + " recruited!", Toast.LENGTH_SHORT).show();
            refreshList();
        } else {
            Toast.makeText(this, "Storage full!", Toast.LENGTH_SHORT).show();
        }
    }

    private void refreshList() {
        List<CrewMember> crew = HubActivity.storage.getCrewList();
        String[] items = new String[crew.size()];
        for (int i = 0; i < crew.size(); i++) {
            CrewMember m = crew.get(i);
            items[i] = m.getId() + " | Lv." + m.getLevel()
                    + " | HP: " + m.getHp() + "/" + m.getMaxHp()
                    + " | ATK: " + m.getAttackPower();
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        lvCrew.setAdapter(adapter);
        tvCount.setText("Crew in storage: " + crew.size() + "/10");
    }
}