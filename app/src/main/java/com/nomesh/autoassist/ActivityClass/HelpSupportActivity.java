package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.nomesh.autoassist.R;

public class HelpSupportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help_support);

        ImageView btnBack = findViewById(R.id.btnBack);
        Button btnReportIssue = findViewById(R.id.btnReportIssue);

        btnBack.setOnClickListener(v -> finish());

        btnReportIssue.setOnClickListener(v -> {
            startActivity(new Intent(HelpSupportActivity.this, SupportRequestActivity.class));
        });
    }
}
