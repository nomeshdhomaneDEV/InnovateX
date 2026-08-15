package com.nomesh.autoassist.ActivityClass;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.entity.StringEntity;

public class SupportRequestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_support_request);

        ImageView btnBack = findViewById(R.id.btnBack);
        EditText etSubject = findViewById(R.id.etSubject);
        EditText etMessage = findViewById(R.id.etMessage);
        Button btnSubmitSupport = findViewById(R.id.btnSubmitSupport);

        btnBack.setOnClickListener(v -> finish());

        btnSubmitSupport.setOnClickListener(v -> {
            String subject = etSubject.getText().toString().trim();
            String message = etMessage.getText().toString().trim();

            if (subject.isEmpty() || message.isEmpty()) {
                Toast.makeText(this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            submitSupportRequest(subject, message);
        });
    }

    private void submitSupportRequest(String subject, String message) {
        try {
            JSONObject jsonParams = new JSONObject();
            jsonParams.put("userId", 1); // Mocked user
            jsonParams.put("subject", subject);
            jsonParams.put("message", message);

            StringEntity entity = new StringEntity(jsonParams.toString());

            ApiClient.post(this, ApiConstants.SUPPORT_URL, entity, "application/json", new AsyncHttpResponseHandler() {
                @Override
                public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                    Toast.makeText(SupportRequestActivity.this, "Support Request Submitted!", Toast.LENGTH_SHORT).show();
                    finish();
                }

                @Override
                public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                    Toast.makeText(SupportRequestActivity.this, "Submission Failed", Toast.LENGTH_SHORT).show();
                }
            });

        } catch (JSONException | UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}
