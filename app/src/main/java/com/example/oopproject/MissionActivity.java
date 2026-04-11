package com.example.oopproject;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.oopproject.mission.Mission;
import com.example.oopproject.threat.*;

public class MissionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mission);

        TextView tvSquadInfo = findViewById(R.id.tvSquadInfo);
        Button btnArmoredDrone   = findViewById(R.id.btnArmoredDrone);
        Button btnBiohazard      = findViewById(R.id.btnBiohazard);
        Button btnPsionic        = findViewById(R.id.btnPsionic);
        Button btnShieldBeast    = findViewById(R.id.btnShieldBeast);
        Button btnStealth        = findViewById(R.id.btnStealth);
        Button btnVoidStalker    = findViewById(R.id.btnVoidStalker);
        Button btnBack           = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        int aliveCount = HubActivity.squad.getAliveMembers().size();
        tvSquadInfo.setText("Squad ready: " + aliveCount + " alive members");

        btnArmoredDrone.setOnClickListener(v ->
                launchMission(new ArmoredDrone("Armored Drone", 40, 6)));
        btnBiohazard.setOnClickListener(v ->
                launchMission(new BiohazardEntity("Biohazard Entity", 30, 5)));
        btnPsionic.setOnClickListener(v ->
                launchMission(new PsionicSwarmer("Psionic Swarmer", 35, 7)));
        btnShieldBeast.setOnClickListener(v ->
                launchMission(new ShieldBeast("Shield Beast", 50, 8)));
        btnStealth.setOnClickListener(v ->
                launchMission(new StealthFighter("Stealth Fighter", 30, 9)));
        btnVoidStalker.setOnClickListener(v ->
                launchMission(new VoidStalker("Void Stalker", 45, 7)));
    }

    private void launchMission(Threat threat) {
        if (HubActivity.squad.getAliveMembers().isEmpty()) {
            Toast.makeText(this, "No alive crew members in squad!", Toast.LENGTH_SHORT).show();
            return;
        }
        // Mission runs on a background thread to avoid blocking UI
        new Thread(() -> {
            Mission mission = new Mission(HubActivity.squad, threat);
            mission.start();
        }).start();

        Toast.makeText(this, "Mission launched vs " + threat.getName() + "!", Toast.LENGTH_SHORT).show();
        finish();
    }
}