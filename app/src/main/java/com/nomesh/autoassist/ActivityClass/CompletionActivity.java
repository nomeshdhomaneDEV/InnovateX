package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.nomesh.autoassist.R;

public class CompletionActivity extends AppCompatActivity {

    private Long requestId;
    private Long providerId;
    private String providerName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_completion);

        Intent intent = getIntent();
        if (intent != null) {
            requestId = intent.getLongExtra("requestId", -1);
            providerId = intent.getLongExtra("providerId", -1);
            providerName = intent.getStringExtra("providerName");
        }

        TextView tvProvider = findViewById(R.id.tvCompletionProvider);
        if (providerName != null && !providerName.isEmpty()) {
            tvProvider.setText(providerName);
        }

        Button btnRate = findViewById(R.id.btnRateService);
        btnRate.setOnClickListener(v -> {
            Intent rateIntent = new Intent(CompletionActivity.this, RatingActivity.class);
            rateIntent.putExtra("requestId", requestId);
            rateIntent.putExtra("providerId", providerId);
            rateIntent.putExtra("providerName", providerName);
            startActivity(rateIntent);
            finish();
        });

        Button btnSkip = findViewById(R.id.btnSkipRating);
        btnSkip.setOnClickListener(v -> {
            Intent mainIntent = new Intent(CompletionActivity.this, MainActivity.class);
            mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(mainIntent);
            finish();
        });
    }
}
