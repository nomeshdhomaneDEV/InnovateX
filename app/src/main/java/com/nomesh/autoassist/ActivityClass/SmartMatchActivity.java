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

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class SmartMatchActivity extends AppCompatActivity {

    private String problemType = "";
    private double latitude = 0.0;
    private double longitude = 0.0;
    private Provider matchedProvider;

    private TextView tvName, tvRating, tvDistance, tvEta, tvPrice;
    private TextView tvReasonDist, tvReasonRating;
    private Button btnViewDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_match);

        Intent intent = getIntent();
        if (intent != null) {
            problemType = intent.getStringExtra("problemType");
            latitude = intent.getDoubleExtra("latitude", 39.7817);
            longitude = intent.getDoubleExtra("longitude", -89.6501);
        }

        ImageView btnBack = findViewById(R.id.btnBackSM);
        btnBack.setOnClickListener(v -> finish());

        tvName = findViewById(R.id.tvSMName);
        tvRating = findViewById(R.id.tvSMRating);
        tvDistance = findViewById(R.id.tvSMDistance);
        tvEta = findViewById(R.id.tvSMEta);
        tvPrice = findViewById(R.id.tvSMPrice);
        tvReasonDist = findViewById(R.id.tvSMReasonDistance);
        tvReasonRating = findViewById(R.id.tvSMReasonRating);

        btnViewDetails = findViewById(R.id.btnViewDetailsSM);
        btnViewDetails.setOnClickListener(v -> {
            if (matchedProvider != null) {
                Intent smIntent = new Intent(SmartMatchActivity.this, ProviderDetailsActivity.class);
                smIntent.putExtra("provider", matchedProvider);
                smIntent.putExtra("problemType", problemType);
                startActivity(smIntent);
            }
        });

        performSmartMatch();
    }

    private void performSmartMatch() {
        RequestParams params = new RequestParams();
        params.put("userId", 1);
        params.put("vehicleId", 1);
        params.put("problemType", problemType);
        params.put("latitude", String.valueOf(latitude));
        params.put("longitude", String.valueOf(longitude));

        Toast.makeText(this, "Calculating best match...", Toast.LENGTH_SHORT).show();

        ApiClient.post(ApiConstants.BASE_URL + "/matching", params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String responseStr = new String(responseBody);
                    JSONObject obj = new JSONObject(responseStr);

                    matchedProvider = new Provider();
                    matchedProvider.setId(obj.getLong("id"));
                    matchedProvider.setName(obj.getString("name"));
                    matchedProvider.setRating(obj.getDouble("rating"));
                    matchedProvider.setDistance(obj.getDouble("distance"));
                    matchedProvider.setEstimatedArrival(obj.getInt("estimatedArrival"));
                    matchedProvider.setBasePrice(obj.getDouble("basePrice"));
                    matchedProvider.setAvailable(obj.getBoolean("available"));

                    updateUI();

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(SmartMatchActivity.this, "Error parsing match", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(SmartMatchActivity.this, "SmartMatch failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateUI() {
        if (matchedProvider != null) {
            tvName.setText(matchedProvider.getName());
            tvRating.setText("★ " + matchedProvider.getRating());
            tvDistance.setText(matchedProvider.getDistance() + " km away");
            tvEta.setText(matchedProvider.getEstimatedArrival() + " mins");
            tvPrice.setText("$" + matchedProvider.getBasePrice());

            tvReasonDist.setText("✓ Closest provider (" + matchedProvider.getDistance() + " km)");
            tvReasonRating.setText("✓ High rating (" + matchedProvider.getRating() + " stars)");

            btnViewDetails.setEnabled(true);
        }
    }
}
