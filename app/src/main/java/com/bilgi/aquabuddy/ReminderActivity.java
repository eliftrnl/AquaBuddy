package com.bilgi.aquabuddy;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ReminderActivity extends AppCompatActivity {

    private Button btnStartTime, btnEndTime, btnFinalSave;
    private Switch switchReminder;
    private Spinner spinnerFrequency;
    private EditText etCustomMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder);

        // Bağlantılar
        btnStartTime = findViewById(R.id.btnStartTime);
        btnEndTime = findViewById(R.id.btnEndTime);
        btnFinalSave = findViewById(R.id.btnFinalSave);
        switchReminder = findViewById(R.id.switchReminder);
        spinnerFrequency = findViewById(R.id.spinnerFrequency);
        etCustomMessage = findViewById(R.id.etCustomMessage);

        // Görsel Saat Seçici (Başlangıç)
        btnStartTime.setOnClickListener(v -> {
            TimePickerDialog timePicker = new TimePickerDialog(this, (view, hour, minute) -> {
                btnStartTime.setText("Start: " + String.format("%02d:%02d", hour, minute));
            }, 8, 0, true);
            timePicker.show();
        });

        // Görsel Saat Seçici (Bitiş)
        btnEndTime.setOnClickListener(v -> {
            TimePickerDialog timePicker = new TimePickerDialog(this, (view, hour, minute) -> {
                btnEndTime.setText("End: " + String.format("%02d:%02d", hour, minute));
            }, 23, 0, true);
            timePicker.show();
        });

        // Kaydet ve Analize Git
        btnFinalSave.setOnClickListener(v -> {
            Toast.makeText(this, "Settings Saved! ⏰", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ReminderActivity.this, AnalysisActivity.class);
            startActivity(intent);
        });
    }
}