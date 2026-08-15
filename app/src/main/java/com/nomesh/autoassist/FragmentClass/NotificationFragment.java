package com.nomesh.autoassist.FragmentClass;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.AdapterClass.NotificationAdapter;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.Notification;
import com.nomesh.autoassist.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class NotificationFragment extends Fragment {

    private RecyclerView rvNotifications;
    private LinearLayout emptyStateNotifications;
    private NotificationAdapter adapter;
    private List<Notification> notificationList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notification, container, false);

        rvNotifications = view.findViewById(R.id.rvNotifications);
        emptyStateNotifications = view.findViewById(R.id.emptyStateNotifications);
        TextView btnMarkAllRead = view.findViewById(R.id.btnMarkAllRead);

        rvNotifications.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new NotificationAdapter(getContext(), notificationList, (notification, position) -> markAsRead(notification, position));
        rvNotifications.setAdapter(adapter);

        btnMarkAllRead.setOnClickListener(v -> Toast.makeText(getContext(), "Mark all read (Not fully implemented on backend yet)", Toast.LENGTH_SHORT).show());

        loadNotifications();

        return view;
    }

    private void loadNotifications() {
        String url = ApiConstants.BASE_URL + "/notifications/user/1"; // Hardcoded userId=1

        ApiClient.get(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String jsonStr = new String(responseBody);
                    JSONArray arr = new JSONArray(jsonStr);
                    
                    notificationList.clear();
                    for (int i = 0; i < arr.length(); i++) {
                        JSONObject obj = arr.getJSONObject(i);
                        Notification notif = new Notification();
                        notif.setId(obj.getLong("id"));
                        notif.setTitle(obj.getString("title"));
                        notif.setMessage(obj.getString("message"));
                        notif.setRead(obj.getBoolean("read")); // Note: "isRead" usually mapped to "read" by Jackson
                        
                        notificationList.add(notif);
                    }
                    
                    Collections.reverse(notificationList);
                    adapter.notifyDataSetChanged();
                    checkEmptyState();

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Error parsing notifications", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getContext(), "Failed to load notifications", Toast.LENGTH_SHORT).show();
                checkEmptyState();
            }
        });
    }

    private void markAsRead(Notification notification, int position) {
        if (notification.isRead()) return; // already read

        String url = ApiConstants.BASE_URL + "/notifications/" + notification.getId() + "/read";
        ApiClient.put(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                notification.setRead(true);
                adapter.notifyItemChanged(position);
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                // Ignore silent failure
            }
        });
    }

    private void checkEmptyState() {
        if (notificationList.isEmpty()) {
            rvNotifications.setVisibility(View.GONE);
            emptyStateNotifications.setVisibility(View.VISIBLE);
        } else {
            rvNotifications.setVisibility(View.VISIBLE);
            emptyStateNotifications.setVisibility(View.GONE);
        }
    }
}
