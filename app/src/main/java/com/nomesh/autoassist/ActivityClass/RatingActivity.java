package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.R;

import cz.msebera.android.httpclient.Header;

public class RatingActivity extends AppCompatActivity {

    private Long requestId;
    private Long providerId;
    private int currentRating = 0;
    
    private ImageView[] stars = new ImageView[5];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);

        Intent intent = getIntent();
        if (intent != null) {
            requestId = intent.getLongExtra("requestId", -1);
            providerId = intent.getLongExtra("providerId", -1);
            String providerName = intent.getStringExtra("providerName");

            TextView tvName = findViewById(R.id.tvRatingProviderName);
            if (providerName != null && !providerName.isEmpty()) {
                tvName.setText(providerName);
            }
        }

        ImageView btnBack = findViewById(R.id.btnBackRating);
        btnBack.setOnClickListener(v -> finish());

        stars[0] = findViewById(R.id.star1);
        stars[1] = findViewById(R.id.star2);
        stars[2] = findViewById(R.id.star3);
        stars[3] = findViewById(R.id.star4);
        stars[4] = findViewById(R.id.star5);

        for (int i = 0; i < stars.length; i++) {
            final int ratingValue = i + 1;
            stars[i].setOnClickListener(v -> updateStars(ratingValue));
        }

        Button btnSubmit = findViewById(R.id.btnSubmitRating);
        btnSubmit.setOnClickListener(v -> submitRating());
    }

    private void updateStars(int ratingValue) {
        currentRating = ratingValue;
        for (int i = 0; i < stars.length; i++) {
            if (i < currentRating) {
                stars[i].setImageResource(android.R.drawable.star_on);
                stars[i].setColorFilter(android.graphics.Color.parseColor("#F59E0B"));
            } else {
                stars[i].setImageResource(android.R.drawable.star_off);
                stars[i].setColorFilter(android.graphics.Color.parseColor("#C6C6CD"));
            }
        }
    }

    private void submitRating() {
        if (currentRating == 0) {
            Toast.makeText(this, "Please select a star rating", Toast.LENGTH_SHORT).show();
            return;
        }

        EditText etComment = findViewById(R.id.etRatingComment);
        String comment = etComment.getText().toString().trim();

        RequestParams params = new RequestParams();
        params.put("userId", 1); // hardcoded for now
        params.put("providerId", providerId);
        params.put("requestId", requestId);
        params.put("rating", currentRating);
        params.put("comment", comment);

        Toast.makeText(this, "Submitting rating...", Toast.LENGTH_SHORT).show();

        ApiClient.post(ApiConstants.BASE_URL + "/ratings", params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                Toast.makeText(RatingActivity.this, "Thank you for your feedback!", Toast.LENGTH_LONG).show();
                
                Intent intent = new Intent(RatingActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(RatingActivity.this, "Failed to submit rating", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
