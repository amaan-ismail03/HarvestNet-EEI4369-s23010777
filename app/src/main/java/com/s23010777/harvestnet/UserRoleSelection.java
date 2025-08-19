package com.s23010777.harvestnet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// This activity allows the user to select their role: Farmer or Buyer.
public class UserRoleSelection extends AppCompatActivity {

    // Declare button objects for user role selection
    private Button btnFarmer;
    private Button btnBuyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_role_selection);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_user_role_selection), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Farmer button and set click listener
        btnFarmer = findViewById(R.id.btnFarmer);
        btnFarmer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the Farmer's Dashboard
                Intent intent = new Intent(UserRoleSelection.this, FarmersDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

        // Initialize Buyer button and set click listener
        btnBuyer = findViewById(R.id.btnBuyer);
        btnBuyer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the Buyer's Dashboard
                Intent intent = new Intent(UserRoleSelection.this, BuyerDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}