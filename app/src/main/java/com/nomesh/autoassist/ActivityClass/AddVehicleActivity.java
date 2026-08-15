package com.nomesh.autoassist.ActivityClass;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.R;

import cz.msebera.android.httpclient.Header;

public class AddVehicleActivity extends AppCompatActivity {

    private EditText etBrand, etModel, etYear, etRegNumber;
    private Spinner spinnerFuelType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_vehicle);

        ImageView btnBack = findViewById(R.id.btnBackAddVehicle);
        btnBack.setOnClickListener(v -> finish());

        etBrand = findViewById(R.id.etBrand);
        etModel = findViewById(R.id.etModel);
        etYear = findViewById(R.id.etYear);
        etRegNumber = findViewById(R.id.etRegNumber);
        spinnerFuelType = findViewById(R.id.spinnerFuelType);

        String[] fuelTypes = new String[]{"Petrol", "Diesel", "Electric", "Hybrid"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, fuelTypes);
        spinnerFuelType.setAdapter(adapter);

        Button btnSave = findViewById(R.id.btnSaveVehicle);
        btnSave.setOnClickListener(v -> saveVehicle());
    }

    private void saveVehicle() {
        String brand = etBrand.getText().toString().trim();
        String model = etModel.getText().toString().trim();
        String year = etYear.getText().toString().trim();
        String regNumber = etRegNumber.getText().toString().trim();
        String fuelType = spinnerFuelType.getSelectedItem().toString();

        if (brand.isEmpty() || model.isEmpty() || regNumber.isEmpty()) {
            Toast.makeText(this, "Please fill in required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        RequestParams params = new RequestParams();
        params.put("userId", 1); // Mocked for now per instructions
        params.put("brand", brand);
        params.put("model", model);
        params.put("year", year);
        params.put("vehicleNumber", regNumber);
        params.put("fuelType", fuelType);
        params.put("status", "Active");

        Toast.makeText(this, "Saving Vehicle...", Toast.LENGTH_SHORT).show();

        ApiClient.post(ApiConstants.BASE_URL + "/vehicles", params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                Toast.makeText(AddVehicleActivity.this, "Vehicle Added Successfully", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(AddVehicleActivity.this, "Failed to add vehicle", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
