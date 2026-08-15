package com.nomesh.autoassist.ActivityClass;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.nomesh.autoassist.R;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchNotifications;
    private Switch switchLocation;
    private Switch switchTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        ImageView btnBack = findViewById(R.id.btnBack);
        switchNotifications = findViewById(R.id.switchNotifications);
        switchLocation = findViewById(R.id.switchLocation);
        switchTheme = findViewById(R.id.switchTheme);
        Button btnSavePreferences = findViewById(R.id.btnSavePreferences);

        btnBack.setOnClickListener(v -> finish());

        loadPreferences();

        btnSavePreferences.setOnClickListener(v -> savePreferences());
    }

    private void loadPreferences() {
        SharedPreferences prefs = getSharedPreferences("AutoAssistPrefs", MODE_PRIVATE);
        switchNotifications.setChecked(prefs.getBoolean("notifications", true));
        switchLocation.setChecked(prefs.getBoolean("location", true));
        switchTheme.setChecked(prefs.getBoolean("dark_theme", false));
    }

    private void savePreferences() {
        SharedPreferences.Editor editor = getSharedPreferences("AutoAssistPrefs", MODE_PRIVATE).edit();
        editor.putBoolean("notifications", switchNotifications.isChecked());
        editor.putBoolean("location", switchLocation.isChecked());
        editor.putBoolean("dark_theme", switchTheme.isChecked());
        editor.apply();

        Toast.makeText(this, "Preferences Saved", Toast.LENGTH_SHORT).show();
        finish();
    }
}
