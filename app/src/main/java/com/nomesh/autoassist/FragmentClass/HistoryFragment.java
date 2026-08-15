package com.nomesh.autoassist.FragmentClass;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.AdapterClass.HistoryAdapter;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.AssistanceResponse;
import com.nomesh.autoassist.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class HistoryFragment extends Fragment {

    private RecyclerView rvHistory;
    private LinearLayout emptyStateHistory;
    private HistoryAdapter adapter;
    private List<AssistanceResponse> historyList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        rvHistory = view.findViewById(R.id.rvHistory);
        emptyStateHistory = view.findViewById(R.id.emptyStateHistory);

        rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HistoryAdapter(getContext(), historyList);
        rvHistory.setAdapter(adapter);

        loadHistory();

        return view;
    }

    private void loadHistory() {
        String url = ApiConstants.BASE_URL + "/assistance/user/1"; // Hardcoded userId=1 for hackathon

        ApiClient.get(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String jsonStr = new String(responseBody);
                    JSONArray arr = new JSONArray(jsonStr);
                    
                    historyList.clear();
                    for (int i = 0; i < arr.length(); i++) {
                        JSONObject obj = arr.getJSONObject(i);
                        AssistanceResponse req = new AssistanceResponse();
                        req.setId(obj.getLong("id"));
                        req.setProblemType(obj.optString("problemType"));
                        req.setStatus(obj.optString("status"));
                        req.setLatitude(obj.optDouble("latitude"));
                        req.setLongitude(obj.optDouble("longitude"));
                        
                        if (!obj.isNull("providerId")) {
                            req.setProviderId(obj.getLong("providerId"));
                        }
                        
                        historyList.add(req);
                    }
                    
                    // Reverse list to show newest first
                    Collections.reverse(historyList);
                    adapter.notifyDataSetChanged();
                    checkEmptyState();

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Error parsing history", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getContext(), "Failed to load history", Toast.LENGTH_SHORT).show();
                checkEmptyState();
            }
        });
    }

    private void checkEmptyState() {
        if (historyList.isEmpty()) {
            rvHistory.setVisibility(View.GONE);
            emptyStateHistory.setVisibility(View.VISIBLE);
        } else {
            rvHistory.setVisibility(View.VISIBLE);
            emptyStateHistory.setVisibility(View.GONE);
        }
    }
}
