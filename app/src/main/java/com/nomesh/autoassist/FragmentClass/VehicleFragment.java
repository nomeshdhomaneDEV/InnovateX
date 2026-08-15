package com.nomesh.autoassist.FragmentClass;

import android.content.Intent;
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

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.ActivityClass.AddVehicleActivity;
import com.nomesh.autoassist.AdapterClass.VehicleAdapter;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.Vehicle;
import com.nomesh.autoassist.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class VehicleFragment extends Fragment {

    private RecyclerView rvVehicles;
    private LinearLayout emptyStateVehicles;
    private VehicleAdapter adapter;
    private List<Vehicle> vehicleList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vehicle, container, false);

        rvVehicles = view.findViewById(R.id.rvVehicles);
        emptyStateVehicles = view.findViewById(R.id.emptyStateVehicles);
        FloatingActionButton fabAddVehicle = view.findViewById(R.id.fabAddVehicle);

        rvVehicles.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new VehicleAdapter(getContext(), vehicleList, this::checkEmptyState);
        rvVehicles.setAdapter(adapter);

        fabAddVehicle.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddVehicleActivity.class);
            startActivityForResult(intent, 100);
        });

        loadVehicles();

        return view;
    }

    private void loadVehicles() {
        String url = ApiConstants.BASE_URL + "/vehicles/user/1"; // Hardcoded userId=1 for hackathon

        ApiClient.get(url, null, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String jsonStr = new String(responseBody);
                    JSONArray arr = new JSONArray(jsonStr);
                    
                    vehicleList.clear();
                    for (int i = 0; i < arr.length(); i++) {
                        JSONObject obj = arr.getJSONObject(i);
                        Vehicle v = new Vehicle();
                        v.setId(obj.getLong("id"));
                        v.setBrand(obj.optString("brand"));
                        v.setModel(obj.optString("model"));
                        v.setVehicleNumber(obj.optString("vehicleNumber"));
                        v.setFuelType(obj.optString("fuelType"));
                        vehicleList.add(v);
                    }
                    adapter.notifyDataSetChanged();
                    checkEmptyState();

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Error parsing vehicles", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getContext(), "Failed to load vehicles", Toast.LENGTH_SHORT).show();
                checkEmptyState();
            }
        });
    }

    private void checkEmptyState() {
        if (vehicleList.isEmpty()) {
            rvVehicles.setVisibility(View.GONE);
            emptyStateVehicles.setVisibility(View.VISIBLE);
        } else {
            rvVehicles.setVisibility(View.VISIBLE);
            emptyStateVehicles.setVisibility(View.GONE);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == getActivity().RESULT_OK) {
            loadVehicles(); // Refresh list after adding
        }
    }
}
