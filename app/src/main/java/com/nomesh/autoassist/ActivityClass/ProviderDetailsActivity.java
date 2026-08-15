package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.nomesh.autoassist.ModelClass.Provider;
import com.nomesh.autoassist.R;

public class ProviderDetailsActivity extends AppCompatActivity {

    private Provider provider;
    private String problemType = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_details);

        Intent intent = getIntent();
        if (intent != null) {
            provider = (Provider) intent.getSerializableExtra("provider");
            problemType = intent.getStringExtra("problemType");
        }

        ImageView btnBack = findViewById(R.id.btnBackPD);
        btnBack.setOnClickListener(v -> finish());

        if (provider != null) {
            TextView tvName = findViewById(R.id.tvPDName);
            TextView tvRating = findViewById(R.id.tvPDRating);
            TextView tvDistance = findViewById(R.id.tvPDDistance);
            TextView tvEta = findViewById(R.id.tvPDEta);
            TextView tvPrice = findViewById(R.id.tvPDPrice);

            tvName.setText(provider.getName());
            tvRating.setText("★ " + provider.getRating());
            tvDistance.setText(provider.getDistance() + " km away");
            tvEta.setText(provider.getEstimatedArrival() + " mins");
            tvPrice.setText("$" + provider.getBasePrice());
        }

        Button btnRequestAssistance = findViewById(R.id.btnRequestAssistance);
        btnRequestAssistance.setOnClickListener(v -> {
            Intent confirmIntent = new Intent(ProviderDetailsActivity.this, ConfirmRequestActivity.class);
            confirmIntent.putExtra("provider", provider);
            confirmIntent.putExtra("problemType", problemType);
            startActivity(confirmIntent);
        });
    }
}
