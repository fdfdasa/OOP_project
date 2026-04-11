package com.example.oopproject;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;

import com.example.oopproject.medBay.Medbay;
import com.example.oopproject.simulator.Simulator;
import com.example.oopproject.squad.Squad;
import com.example.oopproject.storage.Storage;

public class HubActivity extends AppCompatActivity {

    // Shared game state — static so all Activities can access it
    public static Storage storage = new Storage();
    public static Squad squad = new Squad(4);
    public static Medbay medbay = new Medbay();
    public static Simulator simulator = new Simulator();
    public static int day = 1;

    private TextView tvDay;
    private TextView tvSquadStatus;
    private TextView tvMedbayStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hub);

        tvDay = findViewById(R.id.tvDay);
        tvSquadStatus = findViewById(R.id.tvSquadStatus);
        tvMedbayStatus = findViewById(R.id.tvMedbayStatus);

        Button btnStorage = findViewById(R.id.btnStorage);
        Button btnSquad = findViewById(R.id.btnSquad);
        Button btnSimulator = findViewById(R.id.btnSimulator);
        Button btnMedbay = findViewById(R.id.btnMedbay);
        Button btnMission = findViewById(R.id.btnMission);
        Button btnNextDay = findViewById(R.id.btnNextDay);

        btnStorage.setOnClickListener(v -> startActivity(new Intent(this, StorageActivity.class)));
        btnSquad.setOnClickListener(v -> startActivity(new Intent(this, SquadActivity.class)));
        btnSimulator.setOnClickListener(v -> startActivity(new Intent(this, SimulatorActivity.class)));
        btnMedbay.setOnClickListener(v -> startActivity(new Intent(this, MedbayActivity.class)));
        btnMission.setOnClickListener(v -> startActivity(new Intent(this, MissionActivity.class)));

        btnNextDay.setOnClickListener(v -> {
            day++;
            medbay.resetDay();
            updateStatus();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatus();
    }

    private void updateStatus() {
        tvDay.setText("Day " + day);
        tvSquadStatus.setText("Squad: " + squad.getAliveMembers().size() + "/" + squad.getMembers().size() + " alive");
        tvMedbayStatus.setText("Medbay queue: " + medbay.getQueue().size()
                + " | Slots: " + medbay.getSlotsRemaining());
    }
}