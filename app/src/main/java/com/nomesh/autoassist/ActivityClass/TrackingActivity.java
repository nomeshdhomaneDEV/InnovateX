package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.AssistanceResponse;
import com.nomesh.autoassist.R;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class TrackingActivity extends AppCompatActivity {

    private Long requestId;
    private Handler handler;
    private Runnable pollingRunnable;
    private final int POLLING_INTERVAL = 5000; // 5 seconds
    
    private TextView tvStatusTop, tvEtaTop, tvProviderName, tvRating, tvStatusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracking);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("requestId")) {
            requestId = intent.getLongExtra("requestId", -1);
        } else {
            Toast.makeText(this, "Error: Request ID missing", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvStatusTop = findViewById(R.id.tvTrackingStatusTop);
        tvEtaTop = findViewById(R.id.tvTrackingEtaTop);
        tvProviderName = findViewById(R.id.tvTrackingProviderName);
        tvRating = findViewById(R.id.tvTrackingRating);
        tvStatusText = findViewById(R.id.tvStatusText);

        ImageView btnBack = findViewById(R.id.btnBackTracking);
        btnBack.setOnClickListener(v -> finish());
        
        Button btnCancel = findViewById(R.id.btnCancelRequest);
        btnCancel.setOnClickListener(v -> {
            stopPolling();
            Toast.makeText(this, "Request Cancelled", Toast.LENGTH_SHORT).show();
            finish();
        });

        handler = new Handler();
        pollingRunnable = new Runnable() {
            @Override
            public void run() {
                fetchTrackingStatus();
                handler.postDelayed(this, POLLING_INTERVAL);
            }
        };

        // Start polling immediately
        handler.post(pollingRunnable);
    }

    private void fetchTrackingStatus() {
        String url = ApiConstants.BASE_URL + "/assistance/" + requestId;

        ApiClient.get(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String responseStr = new String(responseBody);
                    JSONObject obj = new JSONObject(responseStr);

                    AssistanceResponse response = new AssistanceResponse();
                    response.setRequestId(obj.getLong("requestId"));
                    response.setStatus(obj.getString("status"));
                    
                    if (obj.has("providerName")) response.setProviderName(obj.getString("providerName"));
                    if (obj.has("providerId")) response.setProviderId(obj.getLong("providerId"));
                    if (obj.has("providerRating")) response.setProviderRating(obj.getDouble("providerRating"));
                    if (obj.has("eta")) response.setEta(obj.getInt("eta"));

                    updateUI(response);

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                // Ignore silent failures to prevent toast spam during polling
            }
        });
    }

    private void updateUI(AssistanceResponse response) {
        String currentStatus = response.getStatus();
        
        tvStatusTop.setText(currentStatus.replace("_", " "));
        tvStatusText.setText("Status: " + currentStatus.replace("_", " "));
        
        if (response.getProviderName() != null) {
            tvProviderName.setText(response.getProviderName());
            tvRating.setText("★ " + response.getProviderRating());
            tvEtaTop.setText(response.getEta() + " mins");
        }

        if (currentStatus.equals("SERVICE_COMPLETED")) {
            stopPolling();
            Intent intent = new Intent(TrackingActivity.this, CompletionActivity.class);
            intent.putExtra("requestId", response.getRequestId());
            intent.putExtra("providerId", response.getProviderId());
            intent.putExtra("providerName", response.getProviderName());
            startActivity(intent);
            finish();
        } else if (currentStatus.equals("CANCELLED")) {
            stopPolling();
            Toast.makeText(this, "Service was cancelled", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void stopPolling() {
        if (handler != null && pollingRunnable != null) {
            handler.removeCallbacks(pollingRunnable);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopPolling();
    }
}
