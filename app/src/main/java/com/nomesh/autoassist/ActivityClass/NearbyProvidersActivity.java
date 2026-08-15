package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.AdapterClass.ProviderAdapter;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.Provider;
import com.nomesh.autoassist.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class NearbyProvidersActivity extends AppCompatActivity {

    private RecyclerView rvProviders;
    private ProviderAdapter adapter;
    private List<Provider> providerList;
    private TextView tvEmptyProviders;
    private String problemType = "";
    private double latitude = 0.0;
    private double longitude = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nearby_providers);

        Intent intent = getIntent();
        if (intent != null) {
            problemType = intent.getStringExtra("problemType");
            latitude = intent.getDoubleExtra("latitude", 39.7817);
            longitude = intent.getDoubleExtra("longitude", -89.6501);
        }

        ImageView btnBack = findViewById(R.id.btnBackProvider);
        btnBack.setOnClickListener(v -> finish());

        LinearLayout btnSmartMatch = findViewById(R.id.btnSmartMatch);
        btnSmartMatch.setOnClickListener(v -> {
            Intent smIntent = new Intent(NearbyProvidersActivity.this, SmartMatchActivity.class);
            smIntent.putExtra("problemType", problemType);
            smIntent.putExtra("latitude", latitude);
            smIntent.putExtra("longitude", longitude);
            startActivity(smIntent);
        });

        rvProviders = findViewById(R.id.rvProviders);
        tvEmptyProviders = findViewById(R.id.tvEmptyProviders);

        rvProviders.setLayoutManager(new LinearLayoutManager(this));
        providerList = new ArrayList<>();
        adapter = new ProviderAdapter(this, providerList);
        rvProviders.setAdapter(adapter);

        fetchNearbyProviders();
    }

    private void fetchNearbyProviders() {
        String url = ApiConstants.BASE_URL + "/providers/nearby?latitude=" + latitude + "&longitude=" + longitude;

        ApiClient.get(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String responseStr = new String(responseBody);
                    JSONArray jsonArray = new JSONArray(responseStr);
                    providerList.clear();

                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject obj = jsonArray.getJSONObject(i);
                        Provider provider = new Provider();
                        provider.setId(obj.getLong("id"));
                        provider.setName(obj.getString("name"));
                        provider.setRating(obj.getDouble("rating"));
                        provider.setDistance(obj.getDouble("distance"));
                        provider.setEstimatedArrival(obj.getInt("estimatedArrival"));
                        provider.setBasePrice(obj.getDouble("basePrice"));
                        provider.setAvailable(obj.getBoolean("available"));
                        providerList.add(provider);
                    }

                    if (providerList.isEmpty()) {
                        rvProviders.setVisibility(View.GONE);
                        tvEmptyProviders.setVisibility(View.VISIBLE);
                    } else {
                        rvProviders.setVisibility(View.VISIBLE);
                        tvEmptyProviders.setVisibility(View.GONE);
                        adapter.notifyDataSetChanged();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(NearbyProvidersActivity.this, "Error parsing providers", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(NearbyProvidersActivity.this, "Failed to load providers", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
