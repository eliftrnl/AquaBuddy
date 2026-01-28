package com.bilgi.aquabuddy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Loads the activity_info.xml layout
        setContentView(R.layout.activity_info);

        // Find the button from the XML layout
        Button btnGo = findViewById(R.id.btnGoToReminder);

        // Set a click listener for the button
        btnGo.setOnClickListener(v -> {
            // Navigate to ReminderActivity
            Intent intent = new Intent(InfoActivity.this, ReminderActivity.class);
            startActivity(intent);
        });
    }
}