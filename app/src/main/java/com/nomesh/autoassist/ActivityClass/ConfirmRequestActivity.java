package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.Provider;
import com.nomesh.autoassist.R;

import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ConfirmRequestActivity extends AppCompatActivity {

    private Provider provider;
    private String problemType = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm_request);

        Intent intent = getIntent();
        if (intent != null) {
            provider = (Provider) intent.getSerializableExtra("provider");
            problemType = intent.getStringExtra("problemType");
        }

        ImageView btnBack = findViewById(R.id.btnBackCR);
        btnBack.setOnClickListener(v -> finish());

        if (provider != null) {
            TextView tvProblem = findViewById(R.id.tvCRProblem);
            TextView tvProviderName = findViewById(R.id.tvCRProviderName);
            TextView tvEta = findViewById(R.id.tvCREta);
            TextView tvPrice = findViewById(R.id.tvCRPrice);
            TextView tvTotal = findViewById(R.id.tvCRTotal);

            tvProblem.setText(problemType != null && !problemType.isEmpty() ? problemType : "Assistance Required");
            tvProviderName.setText(provider.getName());
            tvEta.setText("ETA: " + provider.getEstimatedArrival() + " mins");
            tvPrice.setText("$" + provider.getBasePrice());
            tvTotal.setText("$" + (provider.getBasePrice() + 2.50));
        }

        Button btnConfirm = findViewById(R.id.btnConfirmRequest);
        btnConfirm.setOnClickListener(v -> {
            submitFinalAssistanceRequest();
        });
    }

    private void submitFinalAssistanceRequest() {
        RequestParams params = new RequestParams();
        params.put("userId", 1); // hardcoded for now
        params.put("vehicleId", 1); // hardcoded for now
        params.put("problemTypeId", 1); // hardcoded for now
        params.put("latitude", "39.7817");
        params.put("longitude", "-89.6501");
        params.put("address", "123 Main St");
        
        if (provider != null) {
            params.put("providerId", provider.getId());
            params.put("estimatedCost", String.valueOf(provider.getBasePrice() + 2.50));
        }

        Toast.makeText(this, "Submitting Request...", Toast.LENGTH_SHORT).show();

        ApiClient.post(ApiConstants.ASSISTANCE_REQUEST, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String responseStr = new String(responseBody);
                    JSONObject obj = new JSONObject(responseStr);
                    long createdRequestId = obj.optLong("id", -1);
                    
                    if (createdRequestId == -1) {
                        Toast.makeText(ConfirmRequestActivity.this, "Error: Request ID not received", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Toast.makeText(ConfirmRequestActivity.this, "Request Created Successfully!", Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(ConfirmRequestActivity.this, TrackingActivity.class);
                    intent.putExtra("requestId", createdRequestId);
                    startActivity(intent);
                    finish();

                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(ConfirmRequestActivity.this, "Error parsing response", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(ConfirmRequestActivity.this, "Failed to submit request", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
