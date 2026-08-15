package com.nomesh.autoassist.ActivityClass;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.nomesh.autoassist.R;

public class NeedHelpActivity extends AppCompatActivity {

    private String selectedProblem = "";
    private Button btnContinue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_need_help);

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        btnContinue = findViewById(R.id.btnContinueToLocation);
        btnContinue.setOnClickListener(v -> {
            if (selectedProblem.isEmpty()) {
                Toast.makeText(NeedHelpActivity.this, "Please select an issue first", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(NeedHelpActivity.this, ConfirmLocationActivity.class);
                intent.putExtra("problemType", selectedProblem);
                startActivity(intent);
            }
        });

        populateGrid();
    }

    private void populateGrid() {
        GridLayout grid = findViewById(R.id.gridOptions);
        String[] problems = {"Flat Tyre", "Battery Dead", "Out of Fuel", "Engine Issue", "Accident", "Other"};
        
        for (String problem : problems) {
            Button btn = new Button(this);
            btn.setText(problem);
            btn.setAllCaps(false);
            btn.setBackgroundColor(Color.WHITE);
            btn.setTextColor(Color.parseColor("#0F172A"));
            
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(16, 16, 16, 16);
            btn.setLayoutParams(params);

            btn.setOnClickListener(v -> {
                selectedProblem = problem;
                Toast.makeText(this, "Selected: " + problem, Toast.LENGTH_SHORT).show();
                // Simple highlight logic could go here
            });
            grid.addView(btn);
        }
    }
}
