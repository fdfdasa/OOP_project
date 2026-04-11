package com.example.oopproject;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.btnStartGame);
        Button btnExit = findViewById(R.id.btnExit);

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, HubActivity.class);
            startActivity(intent);
        });

        btnExit.setOnClickListener(v -> finishAffinity());
    }
}