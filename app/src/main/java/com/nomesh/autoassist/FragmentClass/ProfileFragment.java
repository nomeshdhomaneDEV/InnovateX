package com.nomesh.autoassist.FragmentClass;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.ActivityClass.HelpSupportActivity;
import com.nomesh.autoassist.ActivityClass.LoginActivity;
import com.nomesh.autoassist.ActivityClass.SettingsActivity;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.R;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ProfileFragment extends Fragment {

    private TextView tvProfileName;
    private TextView tvProfileEmail;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvProfileName = view.findViewById(R.id.tvProfileName);
        tvProfileEmail = view.findViewById(R.id.tvProfileEmail);
        LinearLayout btnSettings = view.findViewById(R.id.btnSettings);
        LinearLayout btnHelpSupport = view.findViewById(R.id.btnHelpSupport);
        Button btnLogout = view.findViewById(R.id.btnLogout);

        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(getContext(), SettingsActivity.class));
        });

        btnHelpSupport.setOnClickListener(v -> {
            startActivity(new Intent(getContext(), HelpSupportActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            // Logout logic
            Intent intent = new Intent(getContext(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        loadUserProfile();

        return view;
    }

    private void loadUserProfile() {
        String url = ApiConstants.BASE_URL + "/users/1"; // Using hardcoded userId=1

        ApiClient.get(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String response = new String(responseBody);
                    JSONObject obj = new JSONObject(response);
                    
                    tvProfileName.setText(obj.optString("fullName", "User Name"));
                    tvProfileEmail.setText(obj.optString("email", "Member since 2026"));

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getContext(), "Failed to load profile", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
