package com.example.oopproject;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.oopproject.playerJob.CrewMember;

import java.util.List;

public class MedbayActivity extends AppCompatActivity {

    private ListView lvQueue;
    private TextView tvSlots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medbay);

        lvQueue = findViewById(R.id.lvMedbayQueue);
        tvSlots = findViewById(R.id.tvSlotsRemaining);
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Tap a crew member in queue -> treat them
        lvQueue.setOnItemClickListener((parent, view, pos, id) -> {
            List<CrewMember> queue = HubActivity.medbay.getQueue();
            if (pos >= queue.size()) return;
            CrewMember member = queue.get(pos);

            boolean success = HubActivity.medbay.treat(member);
            if (success) {
                Toast.makeText(this, member.getId() + " fully recovered!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No slots remaining today.", Toast.LENGTH_SHORT).show();
            }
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
        tvSlots.setText("Slots remaining today: " + HubActivity.medbay.getSlotsRemaining());

        List<CrewMember> queue = HubActivity.medbay.getQueue();
        if (queue.isEmpty()) {
            lvQueue.setAdapter(new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, new String[]{"No injured crew"}));
            return;
        }

        String[] items = new String[queue.size()];
        for (int i = 0; i < queue.size(); i++) {
            CrewMember m = queue.get(i);
            items[i] = m.getId() + " | HP: " + m.getHp() + "/" + m.getMaxHp()
                    + " | Lv." + m.getLevel() + "  [Tap to treat]";
        }
        lvQueue.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items));
    }
}