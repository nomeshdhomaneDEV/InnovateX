package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.R;

import cz.msebera.android.httpclient.Header;

public class ConfirmLocationActivity extends AppCompatActivity {

    private String problemType = "";
    private double mockLat = 39.7817;
    private double mockLng = -89.6501;
    private String mockAddress = "123 Main St, Springfield, IL 62701";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm_location);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("problemType")) {
            problemType = intent.getStringExtra("problemType");
        }

        ImageView btnBack = findViewById(R.id.btnBackLoc);
        btnBack.setOnClickListener(v -> finish());

        Button btnSubmit = findViewById(R.id.btnSubmitRequest);
        btnSubmit.setOnClickListener(v -> submitAssistanceRequest());
    }

    private void submitAssistanceRequest() {
        Intent intent = new Intent(ConfirmLocationActivity.this, NearbyProvidersActivity.class);
        intent.putExtra("problemType", problemType);
        intent.putExtra("latitude", 39.7817);
        intent.putExtra("longitude", -89.6501);
        startActivity(intent);
    }
}
